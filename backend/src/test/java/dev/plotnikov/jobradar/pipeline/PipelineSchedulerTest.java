package dev.plotnikov.jobradar.pipeline;

import static org.mockito.Mockito.RETURNS_DEEP_STUBS;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import dev.plotnikov.jobradar.config.JobRadarProperties;
import dev.plotnikov.jobradar.settings.Settings;
import dev.plotnikov.jobradar.settings.SettingsService;
import org.junit.jupiter.api.Test;

class PipelineSchedulerTest {
    private final PipelineService pipeline = mock(PipelineService.class);
    private final JobRadarProperties properties = mock(JobRadarProperties.class, RETURNS_DEEP_STUBS);
    private final SettingsService settingsService = mock(SettingsService.class);
    private final Settings settings = new Settings();
    private final PipelineScheduler scheduler = new PipelineScheduler(pipeline, properties, settingsService);

    PipelineSchedulerTest() {
        when(properties.pipeline().enabled()).thenReturn(true);
        when(settingsService.get()).thenReturn(settings);
    }

    @Test
    void dailySearchRunsWhenSwitchedOn() {
        scheduler.daily();
        verify(pipeline).run("SCHEDULE");
    }

    @Test
    void dailySearchSkipsWhenSwitchedOff() {
        settings.setDailySearch(false);
        scheduler.daily();
        verify(pipeline, never()).run("SCHEDULE");
    }
}
