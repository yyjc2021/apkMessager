package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.DTg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28286DTg implements MailboxCallback {

    /* renamed from: $t */
    public final int f1349$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public C28286DTg(C119675ka c119675ka, MailboxFutureImpl mailboxFutureImpl, String str, int i) {
        this.f1349$t = i;
        this.A00 = c119675ka;
        this.A01 = mailboxFutureImpl;
        this.A02 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00cb A[PHI: r13
      0x00cb: PHI (r13v5 java.lang.String) = (r13v0 java.lang.String), (r13v6 java.lang.String) binds: [B:41:0x00c9, B:39:0x00c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d1 A[PHI: r13
      0x00d1: PHI (r13v4 java.lang.String) = (r13v0 java.lang.String), (r13v5 java.lang.String) binds: [B:41:0x00c9, B:43:0x00cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d4 A[PHI: r13 r14
      0x00d4: PHI (r13v1 java.lang.String) = (r13v4 java.lang.String), (r13v5 java.lang.String) binds: [B:45:0x00d2, B:43:0x00cf] A[DONT_GENERATE, DONT_INLINE]
      0x00d4: PHI (r14v0 java.lang.String) = (r14v3 java.lang.String), (r14v4 java.lang.String) binds: [B:45:0x00d2, B:43:0x00cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00da A[PHI: r13 r14
      0x00da: PHI (r13v3 java.lang.String) = (r13v1 java.lang.String), (r13v4 java.lang.String) binds: [B:47:0x00d8, B:45:0x00d2] A[DONT_GENERATE, DONT_INLINE]
      0x00da: PHI (r14v2 java.lang.String) = (r14v0 java.lang.String), (r14v3 java.lang.String) binds: [B:47:0x00d8, B:45:0x00d2] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        Object objA0R;
        C22420AlK c22420AlKA01;
        String str;
        String str2;
        int i;
        String strA0n;
        Mailbox mailbox2;
        MailboxFutureImpl mailboxFutureImpl2;
        MailboxNullable mailboxNullableA0R;
        C22420AlK c22420AlKA012;
        String strA00;
        String str3;
        int i2;
        switch (this.f1349$t) {
            case 0:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c22420AlKA012 = C22420AlK.A01(this, 1);
                strA00 = "MCAMailboxActAttachments";
                str3 = "LoadActAttachmentsMetadata";
                i2 = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, mailboxNullableA0R, i2, i2, strA00, str3, c22420AlKA012);
                return;
            case 1:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c22420AlKA012 = C22420AlK.A01(this, 43);
                strA00 = "MCAMailboxEncryptedBackupsMinos";
                str3 = "MinosFetchSenderDeviceKeysWithPk";
                i2 = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, mailboxNullableA0R, i2, i2, strA00, str3, c22420AlKA012);
                return;
            case 2:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 59);
                str = "MCAMailboxMemories";
                str2 = "GetMemoryXMAForDetailView";
                i = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, 1, str, str2, c22420AlKA01);
                return;
            case 3:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 63);
                str = "MCAMailboxMemories";
                str2 = "SetIsMemoryHidden";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, 1, str, str2, c22420AlKA01);
                return;
            case 4:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                A1B a1b = (A1B) this.A01;
                String str4 = this.A02;
                Object obj2 = this.A00;
                int iA04 = ecsA0e != null ? C18N.A04(ecsA0e) : 0;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                for (int i3 = 0; i3 < iA04; i3++) {
                    if (C24750yX.areEqual(str4, ecsA0e != null ? AbstractC22357AkI.A0q(ecsA0e, i3) : null)) {
                        a1b.A03 = true;
                    } else {
                        List list = a1b.A06;
                        String strValueOf = String.valueOf(ecsA0e != null ? ecsA0e.mResultSet.getNullableLong(i3, 0) : null);
                        String strA0n2 = ecsA0e != null ? AbstractC22357AkI.A0n(ecsA0e, i3) : null;
                        if (strA0n2 == null) {
                            strA0n2 = "";
                        }
                        if (ecsA0e == null || (strA0p = AbstractC22357AkI.A0p(ecsA0e, i3)) == null) {
                            String strA0p = "";
                            if (ecsA0e != null) {
                                String strA0o = AbstractC22357AkI.A0o(ecsA0e, i3);
                                if (strA0o == null) {
                                    strA0o = "";
                                    if (ecsA0e != null) {
                                        String strA0q = AbstractC22357AkI.A0q(ecsA0e, i3);
                                        if (strA0q == null) {
                                            strA0q = "";
                                        }
                                        list.add(new BSQ(strValueOf, strA0n2, strA0p, strA0o, strA0q, 4));
                                        arrayListA0t.add(String.valueOf(ecsA0e != null ? ecsA0e.mResultSet.getNullableLong(i3, 0) : null));
                                        if (ecsA0e != null && (strA0n = AbstractC22357AkI.A0n(ecsA0e, i3)) != null) {
                                            arrayListA0t2.add(strA0n);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (a1b.A03) {
                    AbstractC42681u7.A02(null, null, new C22938AuA(obj2, a1b, null, 37), AbstractC93754aD.A10(), 3);
                    return;
                } else {
                    A1B.A00(a1b, AbstractC12100Xa.A0p(AbstractC16950jO.A1N(a1b.A06), 6));
                    return;
                }
            case 5:
                String strA0v = AbstractC22356AkH.A0v(obj);
                B67 b67 = (B67) this.A01;
                C27591CyC c27591CyC = b67.A03;
                if (c27591CyC == null) {
                    C24750yX.A0O("keyVerificationLogger");
                    throw C0RU.createAndThrow();
                }
                c27591CyC.A01(strA0v);
                B67.A03(b67, strA0v, this.A02, (List) this.A00);
                return;
            default:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c22420AlKA012 = C22420AlK.A01(this, 87);
                strA00 = C18M.A00(140);
                str3 = "ChatEntityImpressionMetadataByMessageId";
                i2 = 0;
                L7B l7b = C479629e.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, mailboxNullableA0R, i2, i2, strA00, str3, c22420AlKA012);
                return;
        }
    }

    public C28286DTg(Object obj, Object obj2, String str, int i) {
        this.f1349$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = str;
    }
}
