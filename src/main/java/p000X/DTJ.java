package p000X;

import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.memories.mca.MailboxMemoriesJNI;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DTJ implements MailboxCallback {

    /* renamed from: $t */
    public final int f1344$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    public DTJ(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, int i) {
        this.f1344$t = i;
        this.A00 = obj3;
        this.A01 = obj5;
        this.A02 = obj4;
        this.A03 = obj;
        this.A05 = str;
        this.A04 = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        HTZ htz;
        C24881Bmw c24881Bmw;
        Throwable securityException;
        Throwable thA0L;
        switch (this.f1344$t) {
            case 0:
                C27256CrU c27256CrU = (C27256CrU) obj;
                C24750yX.A0G(c27256CrU, 0);
                String str = c27256CrU.A02;
                String str2 = c27256CrU.A01;
                Number number = c27256CrU.A00;
                C27749D2k c27749D2k = (C27749D2k) C272118f.A01(82518);
                if (str == null || str.length() == 0 || str2 == null || str2.length() == 0 || number == null) {
                    String str3 = this.A05;
                    htz = (HTZ) this.A02;
                    C27749D2k.A00(C4SK.NOTIFICATION_FETCH_FAILURE, c27749D2k, 1L, str3, htz.A0E());
                    MigColorScheme migColorScheme = (MigColorScheme) this.A01;
                    C24881Bmw c24881Bmw2 = new C24881Bmw();
                    c24881Bmw2.A00 = migColorScheme;
                    c24881Bmw = c24881Bmw2;
                } else {
                    String str4 = this.A05;
                    htz = (HTZ) this.A02;
                    String strA0E = htz.A0E();
                    C27749D2k.A00(C4SK.NOTIFICATION_FETCH_SUCCESS, c27749D2k, C18O.A0Z(), str4, strA0E);
                    long j = C25011Bp2.A05;
                    FbUserSession fbUserSession = (FbUserSession) this.A04;
                    MigColorScheme migColorScheme2 = (MigColorScheme) this.A01;
                    long jLongValue = number.longValue();
                    C24750yX.A0G(fbUserSession, 1);
                    C25011Bp2 c25011Bp2 = new C25011Bp2();
                    c25011Bp2.A01 = fbUserSession;
                    c25011Bp2.A02 = migColorScheme2;
                    c25011Bp2.A04 = str;
                    c25011Bp2.A03 = str2;
                    c25011Bp2.A00 = jLongValue;
                    c24881Bmw = c25011Bp2;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AnonymousClass001.A09().post(new RunnableC28841Dhe((FrameLayout) this.A03, c24881Bmw, (C118825ig) this.A00, htz));
                break;
            case 1:
                MailboxMemoriesJNI.dispatchVOOOOO(13, obj, this.A05, this.A03, this.A04, this.A02);
                ((MailboxObservableImpl) this.A01).setResult(null);
                break;
            case 2:
                if (AnonymousClass001.A1U(obj)) {
                    C41331rM c41331rM = (C41331rM) this.A04;
                    FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                    String str5 = this.A05;
                    C144996pk c144996pk = (C144996pk) this.A03;
                    C70063Ja c70063Ja = (C70063Ja) this.A00;
                    C0M4 c0m4 = (C0M4) this.A02;
                    C22388Ako.A05((C4GJ) c0m4.get(), new F7X(fbUserSession2, c0m4, c144996pk, c41331rM, c70063Ja, str5), 101);
                    break;
                }
                break;
            default:
                C32189F4o c32189F4o = (C32189F4o) this.A00;
                AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A01;
                C4GJ c4gj = (C4GJ) this.A02;
                Object obj2 = this.A03;
                String str6 = this.A05;
                Object obj3 = this.A04;
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                try {
                    Object obj4 = mailboxNullable.value;
                    if (obj4 != null) {
                        if (C18N.A04((ECS) obj4) != 0) {
                            String string = ((ECS) mailboxNullable.value).mResultSet.getString(0, 0);
                            if (!TextUtils.isEmpty(string)) {
                                C37781kC c37781kC = new C37781kC(c4gj);
                                Uri uriA04 = C0C4.A04(string);
                                String queryParameter = uriA04.getQueryParameter(AbstractC50862Ofx.A00(213));
                                if (queryParameter != null) {
                                    String host = uriA04.getHost();
                                    if (host != null) {
                                        c37781kC.A08(queryParameter, 2, Long.parseLong(host), true).addResultCallback((Executor) c32189F4o.A00.get(), new GxG(obj2, obj3, c32189F4o, abstractC62992t9, str6, 6));
                                        break;
                                    } else {
                                        C18960nH.A03(C32189F4o.class, "Failed to parse host from audio url");
                                        thA0L = AnonymousClass001.A0L("Failed to parse host from audio url, host is null");
                                    }
                                } else {
                                    C18960nH.A03(C32189F4o.class, "Failed to parse content token from audio url");
                                    thA0L = AnonymousClass001.A0L("Failed to parse content token from audio url, content token is null");
                                }
                            } else {
                                C18960nH.A03(C32189F4o.class, "Playable url from mailbox api is empty");
                                thA0L = AnonymousClass001.A0L("Preview url from mailbox api is empty");
                            }
                        } else {
                            C18960nH.A03(C32189F4o.class, "Mailbox API returned 0 media attachment");
                            thA0L = AnonymousClass001.A0L("Mailbox API returned 0 media attachment");
                        }
                    } else {
                        C18960nH.A03(C32189F4o.class, "Failed to fetch e2ee audio from mailbox api");
                        thA0L = AnonymousClass001.A0R("loadMediaAttachment method returned null");
                    }
                    abstractC62992t9.setException(thA0L);
                    break;
                } catch (NullPointerException e) {
                    C18960nH.A08(C32189F4o.class, "Failed to parse audio uri returned by mailbox api", e, e);
                    securityException = AnonymousClass001.A0R("Failed to parse audio uri returned by mailbox api");
                    abstractC62992t9.setException(securityException);
                    return;
                } catch (SecurityException e2) {
                    C18960nH.A08(C32189F4o.class, "Failed to parse audio uri returned by mailbox api", e2, e2);
                    securityException = new SecurityException("Failed to parse audio uri returned by mailbox api", e2);
                    abstractC62992t9.setException(securityException);
                    return;
                }
        }
    }
}
