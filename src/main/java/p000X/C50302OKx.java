package p000X;

import android.text.TextUtils;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.HashMap;
import java.util.Set;

/* renamed from: X.OKx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50302OKx extends HashMap<EnumC46647MJd, Object> {
    public final /* synthetic */ Set val$fields;
    public final /* synthetic */ EnumC46647MJd val$fieldsParamType;

    public C50302OKx(EnumC46647MJd enumC46647MJd, Set set) {
        this.val$fieldsParamType = enumC46647MJd;
        this.val$fields = set;
        put(enumC46647MJd, TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, AnonymousClass001.A0v(set)));
    }
}
