package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.6vi */
/* loaded from: classes4.dex */
public final class C148256vi {
    public static final int A0I = (int) TimeUnit.MINUTES.toMillis(1);
    public long A00;
    public Uri A01;
    public InterfaceC55676Rmd A02;
    public C54003QlR A03;
    public C6BT A04;
    public InterfaceC22246AiQ A05;
    public ListenableFuture A06;
    public Integer A07;
    public boolean A08;
    public boolean A09;
    public final Context A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final FbUserSession A0G;
    public final C137926d9 A0H;

    public C148256vi(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        this.A0G = fbUserSession;
        this.A0A = context;
        this.A0B = C273518x.A00(148438);
        this.A0C = C273518x.A00(16831);
        this.A0D = C273518x.A00(67198);
        this.A0F = C273518x.A00(16398);
        this.A0E = C273318u.A00(68602);
        this.A0H = new C137926d9(false);
        this.A07 = C0RG.A00;
    }

    public static final void A00(final Uri uri, final FbUserSession fbUserSession, final C6BA c6ba, final C148256vi c148256vi, final boolean z) {
        ListenableFuture listenableFuture = c148256vi.A06;
        if (listenableFuture != null) {
            listenableFuture.cancel(false);
            c148256vi.A06 = null;
        }
        String string = uri.toString();
        C24750yX.A0C(string);
        if (string.length() != 0) {
            final C1E4 c1e4A01 = ((C6UY) c148256vi.A0D.A00.get()).A01(fbUserSession, new C1521379v(z, uri));
            c148256vi.A06 = c1e4A01;
            C1E6.A0E(new C4LW() { // from class: X.8tv
                @Override // p000X.C4LW
                public void onFailure(Throwable th) {
                    ListenableFuture listenableFuture2 = c1e4A01;
                    C148256vi c148256vi2 = c148256vi;
                    if (listenableFuture2 == c148256vi2.A06) {
                        InterfaceC09250Jq interfaceC09250JqACl = C18P.A0X().ACl("Downloading audio failed!", 794503196);
                        interfaceC09250JqACl.CxF(th);
                        interfaceC09250JqACl.A8c("remoteURI", uri.toString());
                        interfaceC09250JqACl.report();
                        c148256vi2.A07 = C0RG.A0C;
                        InterfaceC22246AiQ interfaceC22246AiQ = c148256vi2.A05;
                        if (interfaceC22246AiQ != null) {
                            interfaceC22246AiQ.C8e();
                        }
                    }
                }

                @Override // p000X.C4LW
                public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                    Uri uri2 = (Uri) obj;
                    ListenableFuture listenableFuture2 = c1e4A01;
                    C148256vi c148256vi2 = c148256vi;
                    if (listenableFuture2 == c148256vi2.A06) {
                        C148256vi.A01(uri2, c148256vi2);
                        if (z) {
                            return;
                        }
                        c148256vi2.A05(fbUserSession, c6ba, false);
                    }
                }
            }, c1e4A01, (Executor) c148256vi.A0F.A00.get());
            InterfaceC22246AiQ interfaceC22246AiQ = c148256vi.A05;
            if (interfaceC22246AiQ != null) {
                interfaceC22246AiQ.CD1();
            }
        }
    }

    @NeverInline
    public static final void A01(Uri uri, C148256vi c148256vi) {
        c148256vi.A01 = uri;
        InterfaceC22246AiQ interfaceC22246AiQ = c148256vi.A05;
        if (interfaceC22246AiQ != null) {
            interfaceC22246AiQ.C8e();
        }
        c148256vi.A07 = C0RG.A01;
        C54003QlR c54003QlRA03 = ((C82503sC) c148256vi.A0B.A00.get()).A03(uri);
        if (c54003QlRA03 != null) {
            InterfaceC55676Rmd interfaceC55676Rmd = c148256vi.A02;
            if (interfaceC55676Rmd != null) {
                c54003QlRA03.A0B(interfaceC55676Rmd);
            }
            c148256vi.A03 = c54003QlRA03;
        }
    }

    private final boolean A02() {
        C54003QlR c54003QlR;
        if (this.A01 == null) {
            return false;
        }
        if (this.A08) {
            this.A08 = false;
            return false;
        }
        C54003QlR c54003QlR2 = this.A03;
        return (c54003QlR2 == null || !c54003QlR2.A05().equals(this.A01) || (c54003QlR = this.A03) == null || c54003QlR.A02 == null) ? false : true;
    }

    @NeverInline
    public final void A03() {
        C54003QlR c54003QlR;
        if (this.A01 == null || !A02()) {
            return;
        }
        C54003QlR c54003QlR2 = this.A03;
        if (c54003QlR2 == null) {
            throw AnonymousClass001.A0O();
        }
        if (c54003QlR2.A0E() || (c54003QlR = this.A03) == null) {
            return;
        }
        c54003QlR.A07();
    }

    public final void A04(FbUserSession fbUserSession, C6BA c6ba, C6BT c6bt, boolean z) {
        C6BT c6bt2;
        C24750yX.A0G(fbUserSession, 0);
        if (c6bt == null) {
            throw AnonymousClass001.A0O();
        }
        boolean zA02 = ((AnonymousClass713) this.A0E.A00.get()).A02(c6bt);
        if (zA02 == this.A09 && (c6bt2 = this.A04) != null && C24750yX.areEqual(c6bt2.A08, c6bt.A08)) {
            return;
        }
        this.A09 = zA02;
        this.A04 = c6bt;
        this.A07 = C0RG.A00;
        this.A00 = c6bt.A00;
        C54003QlR c54003QlR = this.A03;
        if (c54003QlR != null) {
            if (z) {
                A03();
            }
            c54003QlR.A0C(this.A02);
            this.A03 = null;
        }
        ListenableFuture listenableFuture = this.A06;
        if (listenableFuture != null) {
            listenableFuture.cancel(false);
            this.A06 = null;
        }
        if (this.A09) {
            return;
        }
        C6BT c6bt3 = this.A04;
        String strValueOf = String.valueOf(c6bt3 != null ? c6bt3.A01 : null);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324264999146967L) && AbstractC18140lj.A0d(strValueOf, "/data/", false)) {
            strValueOf = AbstractC10760Rg.A0Z("file://", strValueOf);
        }
        AbstractC130916Dv.A00(new C187418rl(fbUserSession, c6ba, this, strValueOf, 2), ZonePolicy.A0F);
    }

    public final void A05(FbUserSession fbUserSession, C6BA c6ba, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        if (this.A07 != C0RG.A01 || z) {
            InterfaceC22246AiQ interfaceC22246AiQ = this.A05;
            if (interfaceC22246AiQ != null) {
                interfaceC22246AiQ.C8e();
            }
            C6BT c6bt = this.A04;
            if (c6bt != null) {
                String strValueOf = String.valueOf(c6bt.A01);
                if (C18N.A1X(C1CO.A08(), 36324264999146967L) && AbstractC18140lj.A0d(strValueOf, "/data/", false)) {
                    strValueOf = AbstractC10760Rg.A0Z("file://", strValueOf);
                }
                AbstractC130916Dv.A00(new C21281AFk(fbUserSession, c6ba, this, strValueOf, z), ZonePolicy.A0F);
            }
        }
        int iIntValue = this.A07.intValue();
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                InterfaceC22246AiQ interfaceC22246AiQ2 = this.A05;
                if (interfaceC22246AiQ2 != null) {
                    interfaceC22246AiQ2.CKX();
                    return;
                }
                return;
            }
            if (!A02()) {
                C82503sC c82503sC = (C82503sC) C273418w.A0D(this.A0B);
                Uri uri = this.A01;
                if (uri == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C54003QlR c54003QlRA04 = c82503sC.A04(uri, this.A04);
                this.A03 = c54003QlRA04;
                InterfaceC55676Rmd interfaceC55676Rmd = this.A02;
                if (interfaceC55676Rmd != null) {
                    c54003QlRA04.A0B(interfaceC55676Rmd);
                    return;
                }
                return;
            }
            C54003QlR c54003QlR = this.A03;
            if (c54003QlR == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            boolean zA0E = c54003QlR.A0E();
            C54003QlR c54003QlR2 = this.A03;
            if (zA0E) {
                if (c54003QlR2 != null) {
                    c54003QlR2.A09();
                }
            } else if (c54003QlR2 != null) {
                c54003QlR2.A07();
            }
        }
    }

    @NeverInline
    public final void A06(FbUserSession fbUserSession, InterfaceC22246AiQ interfaceC22246AiQ) {
        C24750yX.A0G(fbUserSession, 0);
        if (interfaceC22246AiQ == null) {
            throw AnonymousClass001.A0O();
        }
        this.A05 = interfaceC22246AiQ;
        C8tK c8tK = new C8tK(fbUserSession, this, 1);
        this.A02 = c8tK;
        C54003QlR c54003QlR = this.A03;
        if (c54003QlR != null) {
            c54003QlR.A0B(c8tK);
        }
    }
}
