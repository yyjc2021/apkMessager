package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageNoteBucketPreview;
import com.facebook.user.model.UserKey;

/* renamed from: X.Gcz */
/* loaded from: classes7.dex */
public final class C34647Gcz implements CallerContextable {
    public static final String __redex_internal_original_name = "MontageAdsInsertionManager";
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C36251hR A03;

    public static final int A00(C30291EGv c30291EGv, int i) {
        MontageNoteBucketPreview montageNoteBucketPreview;
        C30294EGz c30294EGzA07;
        MontageBucket montageBucket;
        UserKey userKey;
        C30294EGz c30294EGzA072 = c30291EGv.A07(i - 1);
        return (c30294EGzA072 == null || (montageNoteBucketPreview = c30294EGzA072.A04) == null || (c30294EGzA07 = c30291EGv.A07(i)) == null || (montageBucket = c30294EGzA07.A03) == null || (userKey = montageBucket.A02) == null || !C24750yX.areEqual(montageNoteBucketPreview.A01.A0n.f3830id, userKey.f3830id)) ? i : i + 1;
    }
}
