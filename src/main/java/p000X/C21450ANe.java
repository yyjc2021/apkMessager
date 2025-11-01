package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import com.facebook.stickers.model.Sticker;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.ANe, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21450ANe implements InterfaceC22242AiM {
    public Context A00;
    public FbUserSession A01;
    public C146096ru A02;
    public ThreadKey A03;
    public C205799pX A04;
    public C146136ry A05;
    public C0WC A06;
    public C0WF A07;
    public int A08;
    public C130886Ds A09;
    public InterfaceC164647mX A0A;
    public C201579hQ A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;

    public static C6s0 A00(Integer num, float f) {
        return new C6s0(num, f, EnumC45451zD.A06.A00(), EnumC45451zD.A03.A00());
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C21450ANe c21450ANe) {
        Drawable drawableAlb;
        C146146rz c146146rz;
        InterfaceC164647mX interfaceC164647mX = c21450ANe.A0A;
        C144316oc c144316oc = c21450ANe.A04.A00;
        int i = C144316oc.A18;
        RecyclerView recyclerViewA02 = c144316oc.A0s.A05.A02();
        if (recyclerViewA02 == null || !recyclerViewA02.A0c) {
            if (c21450ANe.A0E) {
                C29V c29v = C29V.A0B;
                Integer num = C0RG.A01;
                C146146rz c146146rz2 = C146146rz.A0L;
                c146146rz = new C146146rz(null, c29v, null, null, null, null, null, A00(C0RG.A00, 36.0f), num, null, null, null, true, false, false, false, false);
            } else if (interfaceC164647mX != null && !C6EI.A0A(interfaceC164647mX) && c21450ANe.A08 > 3) {
                C146146rz c146146rz3 = C146146rz.A0L;
                C6E9 c6e9 = (C6E9) interfaceC164647mX.B09(C6E8.A00);
                c146146rz = new C146146rz(null, c21450ANe.A0A instanceof C5W2 ? C29V.A09 : C29V.A0B, null, null, null, ((AbstractC187088rA) interfaceC164647mX).A05, null, A00(C0RG.A00, 36.0f), C0RG.A01, c6e9 != null ? c6e9.A00 : null, null, null, false, false, false, false, false);
            } else if (c21450ANe.A0D) {
                C29V c29v2 = C29V.A0B;
                Integer num2 = C0RG.A01;
                C146146rz c146146rz4 = C146146rz.A0L;
                c146146rz = new C146146rz(null, c29v2, null, null, null, null, null, A00(C0RG.A00, 36.0f), num2, null, null, null, false, true, false, false, false);
            } else {
                C201579hQ c201579hQ = c21450ANe.A0B;
                if (c201579hQ == null || !c201579hQ.A04) {
                    C146136ry c146136ry = c21450ANe.A05;
                    if (!c146136ry.A0E || c146136ry.A05 || c146136ry.A07 || c146136ry.A08 || !c146136ry.A06) {
                        c146146rz = C146146rz.A0L;
                    } else {
                        C130886Ds c130886Ds = c146136ry.A02;
                        String str = c130886Ds != null ? c130886Ds.A02 : null;
                        C146146rz c146146rz5 = C146146rz.A0L;
                        C29V c29v3 = C29V.A09;
                        Integer num3 = C0RG.A0C;
                        Integer num4 = C0RG.A01;
                        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
                        C6s0 c6s0 = new C6s0(num4, 50.0f, enumC45451zD.A00(), enumC45451zD.A00());
                        C24750yX.A0G(num3, 8);
                        Sticker sticker = c146136ry.A01;
                        if (sticker != null) {
                            c146146rz = new C146146rz(null, c29v3, sticker, null, null, null, null, c6s0, num3, null, str, c146136ry.A04, false, false, true, true, false);
                        } else {
                            InterfaceC77103i2 interfaceC77103i2 = c146136ry.A0B;
                            C2IP c2ip = (C2IP) interfaceC77103i2;
                            BasicEmoji basicEmojiA03 = C2IP.A03(c2ip, str);
                            C57152hC c57152hC = InterfaceC77103i2.A00;
                            BasicEmoji basicEmojiA032 = C2IP.A03(c2ip, C57152hC.A01);
                            if (str == null || basicEmojiA03 == null) {
                                drawableAlb = null;
                            } else if (!C24750yX.areEqual(c146136ry.A03, str) || (drawableAlb = c146136ry.A00) == null) {
                                drawableAlb = interfaceC77103i2.Alb(basicEmojiA03, AbstractC165627oS.A03(c146136ry.A09));
                                c146136ry.A00 = drawableAlb;
                                c146136ry.A03 = str;
                            }
                            c146146rz = new C146146rz(drawableAlb, c29v3, null, basicEmojiA03, basicEmojiA032, null, null, c6s0, num3, null, null, null, false, false, true, true, c146136ry.A0D);
                        }
                    }
                } else {
                    c146146rz = new C146146rz(null, C29V.A09, null, null, null, null, c201579hQ, A00(C0RG.A01, 48.0f), C0RG.A0N, null, null, null, false, false, false, false, false);
                }
            }
        }
        C0WC c0wc = c21450ANe.A06;
        while (!c0wc.AH4(c0wc.getValue(), c146146rz)) {
        }
    }

    @Override // p000X.InterfaceC22242AiM
    public C0WF AcJ() {
        return this.A07;
    }

    @Override // p000X.InterfaceC22242AiM
    public void CBR() {
        this.A0A = null;
        A01(this);
    }

    @Override // p000X.InterfaceC22242AiM
    public void CF8(C170847yH c170847yH, boolean z) {
        int i = c170847yH.A01;
        this.A08 = i;
        int i2 = c170847yH.A00;
        this.A0D = AbstractC165627oS.A1W(i, 7);
        this.A0E = i != i2 && z;
        A01(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0007  */
    @Override // p000X.InterfaceC22242AiM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CQE(boolean z, boolean z2, boolean z3) {
        boolean z4;
        if (z && z3) {
            z4 = false;
            if (z2) {
            }
        } else {
            z4 = true;
        }
        C146136ry c146136ry = this.A05;
        c146136ry.A07 = z4;
        c146136ry.A0C.invoke();
    }

    @Override // p000X.InterfaceC22242AiM
    public void CS1(boolean z) {
        C146136ry c146136ry = this.A05;
        c146136ry.A08 = z;
        c146136ry.A0C.invoke();
    }

    @Override // p000X.InterfaceC22242AiM
    public void CZc(C130886Ds c130886Ds) {
        this.A09 = c130886Ds;
        C146136ry c146136ry = this.A05;
        c146136ry.A02 = c130886Ds;
        if (c146136ry.A0E) {
            String str = c130886Ds != null ? c130886Ds.A02 : null;
            BasicEmoji basicEmojiA03 = C2IP.A03((C2IP) c146136ry.A0B, str);
            C146096ru c146096ru = c146136ry.A0A;
            C130886Ds c130886Ds2 = c146136ry.A02;
            if (c130886Ds2 == null || c130886Ds2.A00 == null || basicEmojiA03 == null || c146096ru == null || !c146096ru.A09.get()) {
                c146136ry.A01 = null;
            } else {
                c146096ru.A03(new AJ0(c146096ru, c146136ry), str);
            }
        } else {
            c146136ry.A01 = null;
        }
        c146136ry.A0C.invoke();
    }

    @Override // p000X.InterfaceC22242AiM
    public void Cc6(InterfaceC164647mX interfaceC164647mX) {
        this.A0A = interfaceC164647mX;
        A01(this);
    }

    @Override // p000X.InterfaceC22242AiM
    public void DIC(List list) {
        boolean z;
        Object next;
        InterfaceC164647mX interfaceC164647mX;
        if (list == null || ((list instanceof Collection) && list.isEmpty())) {
            z = false;
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC170067wz.A00(((C131016Ek) ((InterfaceC21908AcS) it.next())).A01)) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        this.A0C = z;
        if (list != null) {
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it2.next();
                    if (!AbstractC12100Xa.A15(AbstractC23750vr.A07(C5W3.A02, C5W3.A0D, C5W3.A0K), ((C131016Ek) ((InterfaceC21908AcS) next)).A00.AzT())) {
                        break;
                    }
                }
            }
            InterfaceC21908AcS interfaceC21908AcS = (InterfaceC21908AcS) next;
            if (interfaceC21908AcS == null || (interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00) == null) {
                return;
            }
            C146136ry c146136ry = this.A05;
            boolean z2 = !((AbstractC187088rA) interfaceC164647mX).A0F;
            boolean z3 = this.A0C;
            c146136ry.A06 = z2;
            c146136ry.A05 = z3;
            c146136ry.A0C.invoke();
        }
    }

    @Override // p000X.InterfaceC22242AiM
    public void DJg(C201579hQ c201579hQ) {
        if (C24750yX.areEqual(this.A0B, c201579hQ)) {
            return;
        }
        this.A0B = c201579hQ;
        A01(this);
    }
}
