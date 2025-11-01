package p000X;

import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* renamed from: X.EGu */
/* loaded from: classes7.dex */
public final class C30290EGu {
    public static final EK3 A07 = new EK3();
    public final C1079354x A06 = (C1079354x) AbstractC272018e.A05(100813);
    public final C273418w A03 = C273518x.A00(101182);
    public final C273418w A05 = C273518x.A00(65608);
    public final C273418w A01 = AbstractC165607oQ.A0O();
    public final C273418w A04 = C273518x.A00(99625);
    public final C273418w A02 = AbstractC93734aB.A0X();
    public Map A00 = AnonymousClass001.A0w();

    public static final String A00(MontageCard montageCard) {
        String str;
        ImmutableList immutableListA01 = montageCard.A0B;
        if (immutableListA01 == null) {
            immutableListA01 = montageCard.A01();
        }
        return (immutableListA01 == null || immutableListA01.isEmpty() || (str = ((Attachment) C18N.A0p(immutableListA01)).A0N) == null) ? "" : C24750yX.A0W("image/", 1, str) ? "2" : C24750yX.A0W("video/", 1, str) ? "4" : "";
    }

    public final void A01(C30294EGz c30294EGz, Map map) {
        MontageBucket montageBucket;
        UserKey userKey;
        if (c30294EGz == null || (montageBucket = c30294EGz.A03) == null || (userKey = montageBucket.A02) == null || !((C46M) C273418w.A0D(this.A05)).BcN(userKey)) {
            return;
        }
        map.put("an", ConstantsKt.CAMERA_ID_BACK);
    }
}
