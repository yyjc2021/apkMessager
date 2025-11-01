package p000X;

import com.facebook.orca.R;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;

/* renamed from: X.9Vj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C197879Vj extends AHC implements InterfaceC55821RqH, C8DJ, InterfaceC22338Ajz {
    public A27 A00;
    public C51047Oj9 A01;
    public InterfaceC55907Rs9 A02;
    public InterfaceC22205Ahf A03;
    public boolean A04;
    public final C8DC A05;
    public final AtomicBoolean A06;

    public C197879Vj(A27 a27) {
        C24750yX.A0G(a27, 1);
        this.A00 = a27;
        C8DB c8db = new C8DB(4);
        c8db.A00 = 5;
        c8db.A00(new C8DA(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f}), "aPosition");
        c8db.A00(new C8DA(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f}), "aTextureCoord");
        this.A05 = new C8DC(c8db);
        this.A06 = AbstractC93744aC.A10();
        this.A04 = true;
    }

    @Override // p000X.InterfaceC22245AiP
    public Integer AtQ() {
        return C0RG.A00;
    }

    public Map AxG() {
        AnonymousClass001.A0w().put("filter_type", "color");
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC22245AiP
    public String B9p() {
        return this instanceof C197869Vi ? "LowlightRenderer" : "ColorFilterRenderer";
    }

    @Override // p000X.InterfaceC22245AiP
    public boolean C24(C8DF c8df, long j) {
        C24750yX.A0G(c8df, 0);
        AbstractC56314S0i.A02("onDrawFrame", new Object[0]);
        boolean zA04 = c8df.A04();
        if (zA04 != this.A04) {
            this.A04 = zA04;
            C51047Oj9 c51047Oj9 = this.A01;
            if (c51047Oj9 != null) {
                c51047Oj9.A02();
            }
            this.A01 = null;
        }
        if (this.A01 == null) {
            InterfaceC55907Rs9 interfaceC55907Rs9 = this.A02;
            if (interfaceC55907Rs9 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            this.A01 = interfaceC55907Rs9.AIx(R.raw.color_filter_vs, R.raw.color_filter_fs, this.A04);
            this.A06.set(true);
        }
        C51047Oj9 c51047Oj92 = this.A01;
        if (c51047Oj92 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C51046Oj8 c51046Oj8A01 = c51047Oj92.A01();
        if (this.A06.getAndSet(false)) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c51046Oj8A01.A03("sTexture", c8df.A00());
        AbstractC165647oU.A13(c51046Oj8A01, c8df);
        c51046Oj8A01.A01(this.A05);
        return true;
    }

    @Override // p000X.InterfaceC55821RqH
    public void CPH(InterfaceC55820RqG interfaceC55820RqG) {
        C24750yX.A0G(interfaceC55820RqG, 0);
        C8F8 c8f8BLR = interfaceC55820RqG.BLR();
        AbstractC203989mJ abstractC203989mJ = AbstractC203989mJ.$redex_init_class;
        if (c8f8BLR.ordinal() == 1) {
            this.A00 = ((AHE) interfaceC55820RqG).A00;
        } else {
            C18960nH.A02(C197879Vj.class, "Received an event we did not register for");
        }
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYc(InterfaceC55907Rs9 interfaceC55907Rs9) {
        C24750yX.A0G(interfaceC55907Rs9, 0);
        this.A02 = interfaceC55907Rs9;
        InterfaceC22205Ahf interfaceC22205Ahf = this.A03;
        if (interfaceC22205Ahf != null) {
            interfaceC22205Ahf.CmM(this, C8F8.A06);
        }
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYe() {
        InterfaceC22205Ahf interfaceC22205Ahf = this.A03;
        if (interfaceC22205Ahf != null) {
            interfaceC22205Ahf.DGv(this, C8F8.A06);
        }
        C51047Oj9 c51047Oj9 = this.A01;
        if (c51047Oj9 != null) {
            c51047Oj9.A02();
        }
        this.A01 = null;
    }

    @Override // p000X.InterfaceC22245AiP
    public void CwE(InterfaceC55818RqE interfaceC55818RqE) {
    }

    @Override // p000X.C8DJ
    public void D10(InterfaceC56158Rwx interfaceC56158Rwx) {
    }

    @Override // p000X.InterfaceC55821RqH
    public void D42(InterfaceC22205Ahf interfaceC22205Ahf) {
        InterfaceC22205Ahf interfaceC22205Ahf2 = this.A03;
        if (interfaceC22205Ahf2 != null) {
            interfaceC22205Ahf2.DGv(this, C8F8.A06);
        }
        this.A03 = interfaceC22205Ahf;
        if (interfaceC22205Ahf != null) {
            interfaceC22205Ahf.CmM(this, C8F8.A06);
        }
    }

    @Override // p000X.InterfaceC22245AiP
    @Deprecated(message = "")
    public boolean D8y() {
        return false;
    }

    @Override // p000X.InterfaceC22245AiP
    public boolean isEnabled() {
        return false;
    }

    public C197879Vj() {
        this(new A27("default", 0.0f, 0.0f));
    }
}
