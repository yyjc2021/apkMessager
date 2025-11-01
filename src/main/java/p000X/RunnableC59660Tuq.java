package p000X;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.lockbox.LockBoxStorageManager;
import java.util.List;

/* renamed from: X.Tuq, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59660Tuq implements Runnable {
    public static final String __redex_internal_original_name = "MessageExpirationFlagsBackupManagerImpl$syncLatestLockboxFlagsToLocalStorage$1";
    public final /* synthetic */ C22I A00;
    public final /* synthetic */ TVh A01;

    public RunnableC59660Tuq(C22I c22i, TVh tVh) {
        this.A01 = tVh;
        this.A00 = c22i;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0170 A[PHI: r13 r17
      0x0170: PHI (r13v3 long) = (r13v2 long), (r13v5 long) binds: [B:57:0x00f0, B:73:0x0120] A[DONT_GENERATE, DONT_INLINE]
      0x0170: PHI (r17v1 java.lang.String) = (r17v0 java.lang.String), (r17v3 java.lang.String) binds: [B:57:0x00f0, B:73:0x0120] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a3 A[PHI: r11 r15
      0x01a3: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v6 java.lang.String) binds: [B:19:0x005b, B:35:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x01a3: PHI (r15v1 long) = (r15v0 long), (r15v3 long) binds: [B:19:0x005b, B:35:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws InterruptedException {
        String str;
        String strA00;
        BT0 bt0;
        String str2;
        String strA002;
        BT0 bt02;
        String str3;
        Long lA0g;
        String str4;
        List listA0w;
        String str5;
        Long lA0g2;
        List listA0w2;
        String str6;
        Long lA0g3;
        String str7;
        List listA0w3;
        String str8;
        Long lA0g4;
        List listA0w4;
        TVh tVh = this.A01;
        D9I d9i = (D9I) C273418w.A0D(tVh.A03);
        Integer num = C0RG.A02;
        d9i.A04(num, C0RG.A0B);
        String str9 = ((FbUserSessionImpl) tVh.A00).A00;
        String strA003 = AbstractC68933Dq.A00(C0RG.A01);
        String strLockBoxGetLocalSecret = LockBoxStorageManager.lockBoxGetLocalSecret(str9, strA003);
        String str10 = "false";
        String str11 = "false";
        if (strLockBoxGetLocalSecret == null || (listA0w4 = C18O.A0w(strLockBoxGetLocalSecret, ":", 0)) == null || (str = (String) AbstractC12100Xa.A0V(listA0w4)) == null) {
            str = "false";
        }
        long jLongValue = -1;
        long jLongValue2 = (strLockBoxGetLocalSecret == null || (listA0w3 = C18O.A0w(strLockBoxGetLocalSecret, ":", 0)) == null || (str8 = (String) AbstractC12100Xa.A0X(listA0w3)) == null || (lA0g4 = AbstractC18180ln.A0g(str8)) == null) ? -1L : lA0g4.longValue();
        SfL sfLLockBoxGetRemoteSecretWithSource = LockBoxStorageManager.lockBoxGetRemoteSecretWithSource(str9, strA003);
        if (sfLLockBoxGetRemoteSecretWithSource == null) {
            strA00 = "LOCAL";
        } else {
            String str12 = sfLLockBoxGetRemoteSecretWithSource.A01;
            if (str12 != null) {
                List listA0w5 = C18O.A0w(str12, ":", 0);
                if (listA0w5 != null && (str7 = (String) AbstractC12100Xa.A0V(listA0w5)) != null) {
                    str10 = str7;
                }
                List listA0w6 = C18O.A0w(str12, ":", 0);
                if (listA0w6 != null && (str6 = (String) AbstractC12100Xa.A0X(listA0w6)) != null && (lA0g3 = AbstractC18180ln.A0g(str6)) != null) {
                    jLongValue = lA0g3.longValue();
                }
            }
            Integer num2 = sfLLockBoxGetRemoteSecretWithSource.A00;
            if (num2 != null) {
                strA00 = AbstractC68923Dp.A00(num2);
            }
        }
        if (strLockBoxGetLocalSecret != null || sfLLockBoxGetRemoteSecretWithSource == null) {
            if (strLockBoxGetLocalSecret == null) {
                ((D9I) C273418w.A0D(tVh.A03)).A06("LOCK_BOX_RESULT_NULL");
                bt0 = null;
            } else if (sfLLockBoxGetRemoteSecretWithSource == null || jLongValue2 >= jLongValue) {
                TVh.A07(tVh, "lock_box_source_local", str);
                bt0 = new BT0(Boolean.parseBoolean(str), (String) null, 2);
            } else {
                TVh.A07(tVh, strA00, str10);
                bt0 = new BT0(Boolean.parseBoolean(str10), strA00, 2);
            }
        }
        ((D9I) C273418w.A0D(tVh.A03)).A04(num, C0RG.A0D);
        String str13 = ((FbUserSessionImpl) tVh.A00).A00;
        String strA004 = AbstractC68933Dq.A00(C0RG.A0C);
        String strLockBoxGetLocalSecret2 = LockBoxStorageManager.lockBoxGetLocalSecret(str13, strA004);
        if (strLockBoxGetLocalSecret2 == null || (listA0w2 = C18O.A0w(strLockBoxGetLocalSecret2, ":", 0)) == null || (str2 = (String) AbstractC12100Xa.A0V(listA0w2)) == null) {
            str2 = str11;
        }
        long jLongValue3 = -1;
        long jLongValue4 = (strLockBoxGetLocalSecret2 == null || (listA0w = C18O.A0w(strLockBoxGetLocalSecret2, ":", 0)) == null || (str5 = (String) AbstractC12100Xa.A0X(listA0w)) == null || (lA0g2 = AbstractC18180ln.A0g(str5)) == null) ? -1L : lA0g2.longValue();
        SfL sfLLockBoxGetRemoteSecretWithSource2 = LockBoxStorageManager.lockBoxGetRemoteSecretWithSource(str13, strA004);
        if (sfLLockBoxGetRemoteSecretWithSource2 == null) {
            strA002 = "LOCAL";
        } else {
            String str14 = sfLLockBoxGetRemoteSecretWithSource2.A01;
            if (str14 != null) {
                List listA0w7 = C18O.A0w(str14, ":", 0);
                if (listA0w7 != null && (str4 = (String) AbstractC12100Xa.A0V(listA0w7)) != null) {
                    str11 = str4;
                }
                List listA0w8 = C18O.A0w(str14, ":", 0);
                if (listA0w8 != null && (str3 = (String) AbstractC12100Xa.A0X(listA0w8)) != null && (lA0g = AbstractC18180ln.A0g(str3)) != null) {
                    jLongValue3 = lA0g.longValue();
                }
            }
            Integer num3 = sfLLockBoxGetRemoteSecretWithSource2.A00;
            if (num3 != null) {
                strA002 = AbstractC68923Dp.A00(num3);
            }
        }
        if (strLockBoxGetLocalSecret2 != null || sfLLockBoxGetRemoteSecretWithSource2 == null) {
            if (strLockBoxGetLocalSecret2 == null) {
                ((D9I) C273418w.A0D(tVh.A03)).A06("LOCK_BOX_RESULT_NULL");
                bt02 = null;
            } else if (sfLLockBoxGetRemoteSecretWithSource2 == null || jLongValue4 >= jLongValue3) {
                TVh.A07(tVh, "lock_box_source_local", str2);
                bt02 = new BT0(Boolean.parseBoolean(str2), (String) null, 3);
            } else {
                TVh.A07(tVh, strA002, str11);
                bt02 = new BT0(Boolean.parseBoolean(str11), strA002, 3);
            }
        }
        TVh.A04(bt0, tVh);
        TVh.A05(bt02, tVh);
        this.A00.A05(C11260To.A00);
    }
}
