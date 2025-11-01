package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.orca.R$style.C01942;
import com.facebook.smartcapture.capture.DefaultEvidenceRecorderProvider;
import com.facebook.smartcapture.config.ChallengeProvider;
import com.facebook.smartcapture.experimentation.DefaultSelfieCaptureExperimentConfigProvider;
import com.facebook.smartcapture.facetracker.FaceTrackerModelsProvider;
import com.facebook.smartcapture.facetracker.FbTrackerProvider;
import com.facebook.smartcapture.flow.SelfieCaptureConfig;
import com.facebook.smartcapture.logging.SelfieCaptureLogger;
import com.facebook.smartcapture.logging.SelfieCaptureStep;
import com.facebook.smartcapture.logging.SmartCaptureLoggerProvider;
import com.facebook.smartcapture.p109ui.DefaultSelfieCaptureUi;
import com.facebook.smartcapture.resources.DefaultResourcesProvider;
import com.facebook.smartcapture.resources.stringoverride.StringOverrideFactory;
import com.facebook.smartcapture.view.SelfieOnboardingActivity;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QUX {
    public static final List A00 = Collections.unmodifiableList(AbstractC16250gj.A1H(EnumC39886IwV.A03, EnumC39886IwV.A04, EnumC39886IwV.A05));

    public static Intent A00(Context context, DefaultEvidenceRecorderProvider defaultEvidenceRecorderProvider, ChallengeProvider challengeProvider, EnumC52172Pec enumC52172Pec, DefaultSelfieCaptureExperimentConfigProvider defaultSelfieCaptureExperimentConfigProvider, FaceTrackerModelsProvider faceTrackerModelsProvider, FbTrackerProvider fbTrackerProvider, SmartCaptureLoggerProvider smartCaptureLoggerProvider, DefaultResourcesProvider defaultResourcesProvider, StringOverrideFactory stringOverrideFactory, DefaultSelfieCaptureUi defaultSelfieCaptureUi, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Integer num, Integer num2, String str, String str2, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        if (challengeProvider == null) {
            throw AnonymousClass001.A0L("Required value was null.");
        }
        Bundle bundleA0G = C18N.A0G();
        StringOverrideFactory stringOverrideFactory2 = null;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        HashSet hashSetA0e = AbstractC93764aE.A0e("designSystem", hashSetA0x, hashSetA0x);
        Boolean boolValueOf = Boolean.valueOf(z);
        if (stringOverrideFactory != null) {
            stringOverrideFactory2 = stringOverrideFactory;
            hashSetA0e = AbstractC22362AkN.A13("stringOverrideFactory", hashSetA0e);
        }
        SelfieCaptureConfig selfieCaptureConfig = new SelfieCaptureConfig();
        selfieCaptureConfig.A0P = null;
        selfieCaptureConfig.A05 = challengeProvider;
        selfieCaptureConfig.A0H = null;
        selfieCaptureConfig.A0N = num;
        selfieCaptureConfig.A0I = bool;
        selfieCaptureConfig.A0Q = null;
        selfieCaptureConfig.A04 = defaultEvidenceRecorderProvider;
        selfieCaptureConfig.A09 = defaultSelfieCaptureExperimentConfigProvider;
        selfieCaptureConfig.A0J = bool3;
        selfieCaptureConfig.A0A = faceTrackerModelsProvider;
        selfieCaptureConfig.A0C = fbTrackerProvider;
        selfieCaptureConfig.A06 = null;
        selfieCaptureConfig.A0K = boolValueOf;
        selfieCaptureConfig.A0W = false;
        selfieCaptureConfig.A0R = str;
        selfieCaptureConfig.A0B = null;
        selfieCaptureConfig.A0O = num2;
        selfieCaptureConfig.A0S = str2;
        selfieCaptureConfig.A0E = defaultResourcesProvider;
        selfieCaptureConfig.A07 = enumC52172Pec;
        selfieCaptureConfig.A0G = defaultSelfieCaptureUi;
        selfieCaptureConfig.A0T = null;
        selfieCaptureConfig.A0L = bool2;
        selfieCaptureConfig.A0X = z2;
        selfieCaptureConfig.A0Y = z3;
        selfieCaptureConfig.A0Z = z4;
        selfieCaptureConfig.A0a = false;
        selfieCaptureConfig.A0b = z5;
        selfieCaptureConfig.A0M = bool4;
        selfieCaptureConfig.A0D = smartCaptureLoggerProvider;
        selfieCaptureConfig.A0F = stringOverrideFactory2;
        selfieCaptureConfig.A02 = j;
        selfieCaptureConfig.A03 = bundleA0G;
        selfieCaptureConfig.A00 = C01942._name_removed__res_0x7f1f0341;
        selfieCaptureConfig.A01 = C01942._name_removed__res_0x7f1f0340;
        selfieCaptureConfig.A08 = null;
        selfieCaptureConfig.A0U = null;
        selfieCaptureConfig.A0V = Collections.unmodifiableSet(hashSetA0e);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (!Q7W.A00(selfieCaptureConfig, new C53398QFp(context))) {
            return AbstractC53209Q7a.A00(context, selfieCaptureConfig, SelfieCaptureStep.INITIAL);
        }
        SelfieCaptureStep selfieCaptureStep = SelfieCaptureStep.INITIAL;
        Intent intent = new Intent(context, (Class<?>) SelfieOnboardingActivity.class);
        intent.putExtra("selfie_capture_config", selfieCaptureConfig);
        SelfieCaptureLogger.Companion.setIntentPreviousStep(intent, selfieCaptureStep);
        return intent;
    }
}
