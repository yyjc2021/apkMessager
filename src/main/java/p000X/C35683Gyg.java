package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.Gyg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35683Gyg implements MailboxCallback {

    /* renamed from: $t */
    public final int f1993$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final boolean A04;

    public C35683Gyg(MailboxFutureImpl mailboxFutureImpl, C46259LvB c46259LvB, Number number, long j, boolean z) {
        this.f1993$t = 2;
        this.A01 = c46259LvB;
        this.A02 = mailboxFutureImpl;
        this.A00 = j;
        this.A03 = number;
        this.A04 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        switch (this.f1993$t) {
            case 0:
                int i = ((C5RU) obj).A00;
                C82J c82j = (C82J) this.A03;
                if (i != 0) {
                    C82J.A02(c82j);
                    FbUserSession fbUserSession = c82j.A00;
                    long j = this.A00;
                    C24750yX.A0G(fbUserSession, 0);
                    C22369AkV.A07(Long.valueOf(j), 152, 110, 19);
                    C82J.A00((Activity) this.A01, (Context) this.A02, null, 2132034903, 2132034902);
                    break;
                } else {
                    C82J.A02(c82j);
                    C22369AkV.A07(Long.valueOf(this.A00), 151, 110, 19);
                    if (!this.A04) {
                        ((Activity) this.A01).finish();
                        break;
                    }
                }
                break;
            case 1:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                int iA03 = C18P.A03((Number) mailboxNullable.value);
                C82J c82j2 = (C82J) this.A03;
                FbUserSession fbUserSession2 = c82j2.A00;
                C273418w c273418w = AbstractC53212Yw.A04;
                int iA08 = C18N.A08(C1CO.A0B(fbUserSession2, 0), 36601668346976130L);
                Object obj2 = this.A02;
                if (iA03 < iA08) {
                    long j2 = this.A00;
                    ((F89) C273418w.A0D(c82j2.A05)).A01(GyW.A00, new GxD(1, j2, this.A01, obj2, c82j2, this.A04), j2, AbstractC93734aB.A07(C273418w.A00(c82j2.A02)));
                    break;
                } else {
                    C82J.A00((Activity) this.A01, (Context) obj2, null, C82J.A03(c82j2) ? 2132030511 : 2132025327, C82J.A03(c82j2) ? 2132025321 : 2132025326);
                    if (C82J.A03(c82j2)) {
                        C82J.A02(c82j2);
                        ECI.A1A(this.A00, 110);
                        break;
                    }
                }
                break;
            default:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, AbstractC165617oR.A0R(), 0, 1, AbstractC44809L6o.A00(244), "StickerCollection", C30184ECb.A00(this, 46));
                break;
        }
    }

    public C35683Gyg(Activity activity, Context context, C82J c82j, int i, long j, boolean z) {
        this.f1993$t = i;
        this.A03 = c82j;
        if (i != 0) {
            this.A02 = context;
            this.A01 = activity;
            this.A00 = j;
            this.A04 = z;
        } else {
            this.A00 = j;
            this.A04 = z;
            this.A01 = activity;
            this.A02 = context;
        }
    }
}
