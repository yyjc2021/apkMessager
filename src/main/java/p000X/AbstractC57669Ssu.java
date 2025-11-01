package p000X;

import com.facebook.privacy.audience.model.utils.PrivacyParameter;
import com.facebook.privacy.audience.uafprivacyoption.UAFPrivacyOption;
import java.io.IOException;

/* renamed from: X.Ssu, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57669Ssu {
    public static final boolean A00(UAFPrivacyOption uAFPrivacyOption) {
        PrivacyParameter privacyParameter;
        PrivacyParameter.Settings settings;
        String str = uAFPrivacyOption.legacyGraphApiPrivacyJson;
        if (str == null) {
            privacyParameter = null;
        } else {
            try {
                privacyParameter = (PrivacyParameter) C37991kY.A00().A0S(str, PrivacyParameter.class);
            } catch (IOException unused) {
                privacyParameter = null;
            }
        }
        if (privacyParameter == null || (settings = privacyParameter.settings) == null || !settings.noTagExpansion) {
            return uAFPrivacyOption.tagExpansionOptions.size() > 1 && uAFPrivacyOption.currentTagExpansion == MGU.A05;
        }
        return true;
    }
}
