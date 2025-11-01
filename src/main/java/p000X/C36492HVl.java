package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.widget.tiles.BlurThreadTileView;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;

@Deprecated
/* renamed from: X.HVl */
/* loaded from: classes8.dex */
public final class C36492HVl implements CallerContextable {
    public static final CallerContext A0P = CallerContext.A0A(C36492HVl.class, "thread_tile_view", "thread_tile");
    public static final String __redex_internal_original_name = "ThreadTileDrawableController";
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public Drawable A05;
    public Drawable A06;
    public C36750Hcg A07;
    public HW2 A08;
    public C36491HVk A09;
    public InterfaceC78183kB A0A;
    public C53612aB A0B;
    public C53872ab A0C;
    public boolean A0D;
    public C40740JQj[] A0E;
    public Context A0F;
    public InterfaceC76673fl A0G;
    public C53892ad A0H;
    public final C4EB A0I;
    public final C0M4 A0M = C271818c.A00(16440);
    public final C0M4 A0L = AbstractC93744aC.A0G();
    public final C2DT A0K = (C2DT) C272118f.A01(32785);
    public final C5EP A0N = (C5EP) C272118f.A01(49258);
    public final C02S A0J = (C02S) C272118f.A01(131140);
    public final C53882ac A0O = (C53882ac) AbstractC272018e.A06(16804);

    public C36492HVl(C45U c45u) {
        this.A0G = c45u.BBz();
        C49Y c49y = (C49Y) C28231Dh.A01(ECH.A03(), 65619);
        this.A0D = true;
        this.A0I = AbstractC93734aB.A0N(new C1Dq((C4DX) c49y), new EGR(this, 26), "com.facebook.orca.users.ACTION_USERS_UPDATED");
    }

    public static void A00(C2CD c2cd, C36492HVl c36492HVl, int i, boolean z) {
        C40740JQj c40740JQj = c36492HVl.A0E[i];
        if (Objects.equal(c40740JQj.A01, c2cd)) {
            int i2 = c36492HVl.A04;
            InterfaceC78183kB interfaceC78183kB = c36492HVl.A0A;
            if (i2 == (interfaceC78183kB == null ? 0 : interfaceC78183kB.BJu())) {
                return;
            }
        }
        if (c36492HVl.A0C.A03 != null) {
            A01(c36492HVl);
        }
        A04(c36492HVl, i);
        c40740JQj.A01 = c2cd;
        A05(c36492HVl);
        C2F8 c2f8A02 = C2F8.A02(c2cd);
        if (c36492HVl.A0J.A02 == C02P.A0Q && !c36492HVl.A0A.Bbr()) {
            c2f8A02.A0A = EnumC49252Fb.SMALL;
        }
        C4AG c4agA09 = c36492HVl.A0K.A09(c2f8A02.A04(), A0P);
        c40740JQj.A00 = c4agA09;
        c4agA09.DDv(new C36754Hck(c36492HVl, i, z), C18N.A14(c36492HVl.A0M));
    }

    public static void A01(C36492HVl c36492HVl) {
        C53872ab c53872ab = c36492HVl.A0C;
        if (c53872ab.A03 != null) {
            if (Objects.equal(c53872ab.A04, c36492HVl.A0A.AkC())) {
                int i = c36492HVl.A0C.A00;
                InterfaceC78183kB interfaceC78183kB = c36492HVl.A0A;
                if (i == (interfaceC78183kB == null ? 0 : interfaceC78183kB.BJu())) {
                    return;
                }
            }
            c36492HVl.A0C.A01();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A02(C36492HVl c36492HVl) {
        if (c36492HVl.A0D) {
            return;
        }
        InterfaceC78183kB interfaceC78183kB = c36492HVl.A0A;
        int iB2h = interfaceC78183kB != null ? interfaceC78183kB.B2h() : 0;
        c36492HVl.A09.A05(iB2h);
        for (int i = 0; i < c36492HVl.A0E.length; i++) {
            if (i >= iB2h) {
                A04(c36492HVl, i);
            } else {
                InterfaceC78183kB interfaceC78183kB2 = c36492HVl.A0A;
                if (interfaceC78183kB2 != null) {
                    int i2 = c36492HVl.A03;
                    Uri uri = (Uri) interfaceC78183kB2.BMH(i2, i2).get(i);
                    C2CA c2ca = new C2CA();
                    c2ca.A08 = true;
                    C2C8 c2c8 = new C2C8(c2ca);
                    C2F8 c2f8A01 = C2F8.A01(uri);
                    c2f8A01.A04 = c2c8;
                    A00(c2f8A01.A04(), c36492HVl, i, true);
                }
            }
        }
        InterfaceC78183kB interfaceC78183kB3 = c36492HVl.A0A;
        C53882ac.A00(c36492HVl.A0F, interfaceC78183kB3 != null ? interfaceC78183kB3.BJY() : EnumC51172Oe.A0T, c36492HVl.A0B, c36492HVl.A0H);
    }

    public static void A03(C36492HVl c36492HVl) {
        for (C40740JQj c40740JQj : c36492HVl.A0E) {
            if (c40740JQj.A01 != null && c40740JQj.A00 != null) {
                return;
            }
        }
        C36750Hcg c36750Hcg = c36492HVl.A07;
        if (c36750Hcg != null) {
            BlurThreadTileView blurThreadTileView = c36750Hcg.A00;
            if (blurThreadTileView.A08) {
                BlurThreadTileView.A01(AbstractC36439HSu.A0I(blurThreadTileView), blurThreadTileView);
                return;
            }
            ImageView imageView = blurThreadTileView.A03;
            C36492HVl c36492HVl2 = blurThreadTileView.A06;
            Preconditions.checkNotNull(c36492HVl2);
            imageView.setImageDrawable(c36492HVl2.A06);
        }
    }

    public static void A04(C36492HVl c36492HVl, int i) {
        C40740JQj c40740JQj = c36492HVl.A0E[i];
        C4AG c4ag = c40740JQj.A00;
        if (c4ag != null) {
            c4ag.AGF();
            c40740JQj.A00 = null;
        }
        c40740JQj.A01 = null;
        c36492HVl.A09.A04(i);
    }

    public static boolean A05(C36492HVl c36492HVl) {
        if (c36492HVl.A0A.BJY() != EnumC51172Oe.A0c || !c36492HVl.A0C.A02(c36492HVl.A0A.AkC())) {
            return false;
        }
        if (c36492HVl.A00 == 0) {
            InterfaceC78183kB interfaceC78183kB = c36492HVl.A0A;
            c36492HVl.A00 = interfaceC78183kB == null ? 0 : interfaceC78183kB.BJu();
        }
        c36492HVl.A0C.A07.setColor(c36492HVl.A01);
        C53872ab c53872ab = c36492HVl.A0C;
        int i = c36492HVl.A00;
        c53872ab.A05 = true;
        c53872ab.A00 = i;
        return true;
    }

    public void A06(int i) {
        if (i <= 0) {
            Preconditions.checkArgument(false);
            throw C0RU.createAndThrow();
        }
        if (this.A03 != i) {
            this.A03 = i;
            this.A09.A02 = i;
            this.A0A = this.A0A;
            A02(this);
        }
    }

    public void A07(Context context, AttributeSet attributeSet, int i) {
        this.A0F = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A2U, i, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
        this.A05 = typedArrayObtainStyledAttributes.getDrawable(0);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (dimensionPixelSize <= 0) {
            dimensionPixelSize = C0CS.A00(context, 50.0f);
        }
        this.A03 = dimensionPixelSize;
        C40740JQj[] c40740JQjArr = new C40740JQj[3];
        this.A0E = c40740JQjArr;
        int i2 = 0;
        do {
            c40740JQjArr[i2] = new C40740JQj();
            i2++;
        } while (i2 < 3);
        C41611rx c41611rx = C41601rw.A02;
        this.A02 = c41611rx.A00(context);
        this.A01 = c41611rx.A03(context, EnumC41571rt.A1O);
        this.A00 = 0;
        this.A09 = new C36491HVk(context, attributeSet, i);
        C53872ab c53872ab = new C53872ab();
        this.A0C = c53872ab;
        c53872ab.A07.setColor(this.A01);
        if (dimensionPixelSize2 <= 0) {
            dimensionPixelSize2 = C0CS.A05(context.getResources(), C01882._name_removed__res_0x7f1900c8);
        }
        C53872ab c53872ab2 = this.A0C;
        float f = dimensionPixelSize2;
        c53872ab2.A07.setTextSize(f);
        C53872ab.A00(c53872ab2);
        C53872ab c53872ab3 = this.A0C;
        c53872ab3.A07.setTypeface(C2I4.A02.A00(context));
        C53872ab.A00(c53872ab3);
        this.A0C.A02 = EnumC53562a6.TWO_LETTER;
        HW2 hw2 = new HW2();
        this.A08 = hw2;
        AbstractC36436HSr.A0w(context, hw2.A00, C01872._name_removed__res_0x7f1800e6);
        HW2 hw22 = this.A08;
        hw22.A00.setTextSize(f);
        hw22.A01.setEmpty();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A07, i, 0);
        C53622aC c53622aCA00 = AbstractC121705oC.A00(context, typedArrayObtainStyledAttributes2);
        typedArrayObtainStyledAttributes2.recycle();
        c53622aCA00.A00(EnumC51172Oe.A0c, C01892.m4_sms_badge_10);
        this.A0B = new C53612aB(c53622aCA00);
        C53892ad c53892ad = new C53892ad(context.getResources());
        this.A0H = c53892ad;
        Drawable drawable = this.A05;
        C36491HVk c36491HVk = this.A09;
        C53872ab c53872ab4 = this.A0C;
        HW2 hw23 = this.A08;
        this.A06 = new LayerDrawable(drawable == null ? new Drawable[]{c36491HVk, c53872ab4, hw23, c53892ad} : new Drawable[]{c36491HVk, c53872ab4, hw23, drawable, c53892ad});
    }
}
