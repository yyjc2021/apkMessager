package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.53d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1075153d extends HTa {
    public final C273418w A00;
    public final long A01;
    public final InterfaceC164707md A02;
    public final C273418w A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;

    public C1075153d() {
        super(null, null, 1);
        this.A03 = C273518x.A00(131091);
        this.A00 = C273518x.A00(32814);
        this.A09 = ((MobileConfigUnsafeContext) A00(this)).Ac4(36318355124860660L);
        this.A0A = ((MobileConfigUnsafeContext) A00(this)).Ac4(36318355127154437L);
        this.A07 = ((MobileConfigUnsafeContext) A00(this)).Ac4(36318355128006412L);
        this.A01 = ((MobileConfigUnsafeContext) A00(this)).AxI(36599830105232532L);
        this.A08 = ((MobileConfigUnsafeContext) A00(this)).Ac4(36318355128792852L);
        this.A06 = ((MobileConfigUnsafeContext) A00(this)).Ac4(36318355128596241L);
        this.A05 = ((MobileConfigUnsafeContext) A00(this)).Ac4(36318355128661778L);
        this.A04 = ((MobileConfigUnsafeContext) A00(this)).Ac4(36318355129120537L);
        this.A02 = new InterfaceC164707md() { // from class: X.53f
            @Override // p000X.InterfaceC164707md
            public boolean AGX() {
                return ((MobileConfigUnsafeContext) C1075153d.A00(this.A00)).Ac4(2342156025696295329L);
            }

            @Override // p000X.InterfaceC164707md
            public boolean AGY() {
                return ((MobileConfigUnsafeContext) C1075153d.A00(this.A00)).Ac4(2342156025697212842L);
            }

            @Override // p000X.InterfaceC164707md
            public boolean AGZ() {
                return ((MobileConfigUnsafeContext) C1075153d.A00(this.A00)).Ac4(2342156025697147305L);
            }

            @Override // p000X.InterfaceC164707md
            public boolean AGa() {
                return ((MobileConfigUnsafeContext) C1075153d.A00(this.A00)).Ac4(2342156025697212842L);
            }

            @Override // p000X.InterfaceC164707md
            public boolean CiH() {
                return C18N.A1X(C1075153d.A00(this.A00), 36313016481880471L);
            }

            @Override // p000X.InterfaceC164707md
            public Integer CiI() {
                int iA08 = C18N.A08(C1075153d.A00(this.A00), 36594491458521344L);
                if (iA08 != 1) {
                    if (iA08 == 2) {
                        return C0RG.A01;
                    }
                    if (iA08 == 3) {
                        return C0RG.A0C;
                    }
                }
                return C0RG.A00;
            }
        };
    }

    public static final InterfaceC90164Io A00(C1075153d c1075153d) {
        return (InterfaceC90164Io) c1075153d.A03.A00.get();
    }

    @Override // p000X.HTa
    public long A01() {
        return this.A01;
    }

    @Override // p000X.HTa
    public long A02() {
        return ((MobileConfigUnsafeContext) A00(this)).AxI(36594491459897602L);
    }

    @Override // p000X.HTa
    public long A03() {
        return ((MobileConfigUnsafeContext) A00(this)).AxI(36594491460356357L);
    }

    @Override // p000X.HTa
    public InterfaceC164707md A04() {
        return this.A02;
    }

    @Override // p000X.HTa
    public Integer A05() {
        long jA0B = C18N.A0B(A00(this), 36594491459832065L);
        return jA0B == 2 ? C0RG.A00 : jA0B == 1 ? C0RG.A01 : C0RG.A0C;
    }

    @Override // p000X.HTa
    public Integer A06() {
        long jAxI = ((MobileConfigUnsafeContext) A00(this)).AxI(36594491460094212L);
        return jAxI == 2 ? C0RG.A00 : jAxI == 1 ? C0RG.A01 : C0RG.A0C;
    }

    @Override // p000X.HTa
    public Integer A07() {
        long jAxI = ((MobileConfigUnsafeContext) A00(this)).AxI(36594491460028675L);
        return jAxI == 2 ? C0RG.A00 : jAxI == 1 ? C0RG.A01 : C0RG.A0C;
    }

    @Override // p000X.HTa
    public boolean A08() {
        return ((MobileConfigUnsafeContext) A00(this)).Ac4(36321232752493955L);
    }

    @Override // p000X.HTa
    public boolean A09() {
        return this.A04;
    }

    @Override // p000X.HTa
    public boolean A0A() {
        return this.A05;
    }

    @Override // p000X.HTa
    public boolean A0B() {
        return this.A06;
    }

    @Override // p000X.HTa
    public boolean A0C() {
        return this.A07;
    }

    @Override // p000X.HTa
    public boolean A0D() {
        return this.A08;
    }

    @Override // p000X.HTa
    public boolean A0E() {
        return this.A09;
    }

    @Override // p000X.HTa
    public boolean A0F() {
        return this.A0A;
    }

    @Override // p000X.HTa
    public boolean A0G() {
        return ((MobileConfigUnsafeContext) A00(this)).Ac4(36313016482404766L);
    }

    @Override // p000X.HTa
    public boolean A0H() {
        return ((MobileConfigUnsafeContext) A00(this)).Ac4(36313016482339229L);
    }

    @Override // p000X.HTa
    public boolean A0I() {
        return ((MobileConfigUnsafeContext) A00(this)).Ac4(36313016482273692L);
    }

    @Override // p000X.HTa
    public boolean A0J() {
        return ((MobileConfigUnsafeContext) A00(this)).Ac4(36313016482208155L);
    }

    @Override // p000X.HTa
    public boolean A0K() {
        return ((MobileConfigUnsafeContext) A00(this)).Ac4(36313016482077082L);
    }

    @Override // p000X.HTa
    public boolean A0L() {
        return ((MobileConfigUnsafeContext) A00(this)).Ac4(36313016481356181L);
    }

    @Override // p000X.HTa
    public boolean A0M() {
        return C18N.A1X(A00(this), 36313016482666914L);
    }

    @Override // p000X.HTa
    public boolean A0N() {
        return true;
    }

    @Override // p000X.HTa
    public boolean A0O() {
        return ((MobileConfigUnsafeContext) A00(this)).Ac4(2342156025696491939L);
    }

    @Override // p000X.HTa
    public boolean A0P() {
        return ((MobileConfigUnsafeContext) A00(this)).Ac4(36313016483060135L);
    }

    @Override // p000X.HTa
    public boolean A0Q() {
        return ((MobileConfigUnsafeContext) A00(this)).Ac4(2342156025696557476L);
    }

    @Override // p000X.HTa
    public boolean A0R() {
        return ((MobileConfigUnsafeContext) A00(this)).Ac4(36313016480635280L);
    }

    @Override // p000X.HTa
    public boolean A0S() {
        return ((MobileConfigUnsafeContext) A00(this)).Ac4(36313016481094036L);
    }

    @Override // p000X.HTa
    public boolean A0T() {
        return ((MobileConfigUnsafeContext) A00(this)).Ac4(2342156025696688550L);
    }

    @Override // p000X.HTa
    public boolean A0U() {
        return ((MobileConfigUnsafeContext) A00(this)).Ac4(2342156025696623013L);
    }

    @Override // p000X.HTa
    public boolean A0V(Uri uri) {
        if (!C18N.A1X(A00(this), 36318355132659505L)) {
            return true;
        }
        if (uri != null) {
            try {
                if (uri.getQueryParameter("cstp") != null) {
                    return true;
                }
            } catch (UnsupportedOperationException unused) {
                return false;
            }
        }
        return false;
    }

    @Override // p000X.HTa
    public boolean A0W(ContextChain contextChain, Object obj) {
        return ((C2CL) C273418w.A0D(this.A00)).A0E(contextChain, C0RG.A0C, obj);
    }

    @Override // p000X.HTa
    public boolean A0X(ContextChain contextChain, Object obj) {
        return ((C2CL) C273418w.A0D(this.A00)).A0E(contextChain, C0RG.A00, obj);
    }

    @Override // p000X.HTa
    public boolean A0Y(Object obj) {
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof String)) {
            if (!(obj instanceof CallerContext)) {
                return obj instanceof C140046gx;
            }
            obj = ((CallerContext) obj).A0G();
        }
        return C24750yX.areEqual(obj, "BloksImageComponent");
    }
}
