package p000X;

import android.graphics.RectF;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R;
import com.facebook.photos.creativeediting.model.RelativeImageOverlayParams;
import com.facebook.photos.creativeediting.model.StickerParams;
import com.facebook.photos.creativeediting.model.SwipeableParams;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;

/* loaded from: classes10.dex */
public final class RA8 implements InterfaceC22245AiP, InterfaceC55821RqH, C8DJ, InterfaceC22339Ak0 {
    public int A00;
    public int A01;
    public RectF A02;
    public InterfaceC55907Rs9 A03;
    public C51047Oj9 A04;
    public C23861BOo A05;
    public InterfaceC22205Ahf A06;
    public final C273418w A08 = C273318u.A00(83252);
    public final List A09 = AnonymousClass001.A0t();
    public final RectF A07 = AbstractC50864Ofz.A0R();
    public volatile boolean A0A = true;

    public RA8(C23861BOo c23861BOo) {
        this.A05 = c23861BOo;
    }

    private final SwipeableParams A00() {
        String strA0m;
        C23861BOo c23861BOo = this.A05;
        if (c23861BOo == null || (strA0m = c23861BOo.A0m()) == null) {
            return null;
        }
        C48280MyX c48280MyX = (C48280MyX) C273418w.A0D(this.A08);
        float f = this.A01;
        RectF rectF = this.A07;
        float fWidth = f * rectF.width();
        RectF rectFA0R = this.A02;
        if (rectFA0R == null) {
            rectFA0R = AbstractC50864Ofz.A0R();
        }
        int iWidth = (int) (fWidth * rectFA0R.width());
        float fHeight = this.A00 * rectF.height();
        RectF rectFA0R2 = this.A02;
        if (rectFA0R2 == null) {
            rectFA0R2 = AbstractC50864Ofz.A0R();
        }
        return c48280MyX.A00(c23861BOo, strA0m, iWidth, (int) (fHeight * rectFA0R2.height()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void A01() {
        int size;
        RectF rectFA0R = this.A02;
        if (rectFA0R == null) {
            rectFA0R = AbstractC50864Ofz.A0R();
        }
        SwipeableParams swipeableParamsA00 = A00();
        int i = 0;
        if (swipeableParamsA00 != null) {
            SwipeableParams swipeableParamsA002 = A00();
            if (swipeableParamsA002 != null) {
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) swipeableParamsA002.A03);
                C24750yX.A0C(immutableListCopyOf);
                size = immutableListCopyOf.size();
            } else {
                size = 0;
            }
            List list = this.A09;
            int size2 = list.size();
            if (size > size2) {
                int i2 = size - size2;
                for (int i3 = 0; i3 < i2; i3++) {
                    RA6 ra6 = new RA6(null);
                    ra6.A01.A0P = false;
                    InterfaceC55907Rs9 interfaceC55907Rs9 = this.A03;
                    if (interfaceC55907Rs9 != null) {
                        ra6.CYc(interfaceC55907Rs9);
                        ra6.CYY(this.A01, this.A00);
                        ra6.CYd(this.A07);
                    }
                    list.add(ra6);
                }
            }
            ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) swipeableParamsA00.A03);
            C24750yX.A0C(immutableListCopyOf2);
            if (immutableListCopyOf2.size() > list.size()) {
                throw C18N.A0k();
            }
            while (i < immutableListCopyOf2.size()) {
                StickerParams stickerParams = (StickerParams) immutableListCopyOf2.get(i);
                RA6 ra62 = (RA6) list.get(i);
                Uri uriBME = stickerParams.BME();
                String string = uriBME != null ? uriBME.toString() : null;
                C48675NGk c48675NGk = new C48675NGk();
                c48675NGk.A0A = string;
                c48675NGk.A02((stickerParams.overlayParams.A01 * rectFA0R.width()) + rectFA0R.left);
                c48675NGk.A03((stickerParams.overlayParams.A03 * rectFA0R.height()) + rectFA0R.top);
                c48675NGk.A04(stickerParams.overlayParams.A04 * rectFA0R.width());
                c48675NGk.A01(stickerParams.overlayParams.A00 * rectFA0R.height());
                ra62.A00(new RelativeImageOverlayParams(c48675NGk));
                i++;
            }
        }
        while (true) {
            List list2 = this.A09;
            if (i >= list2.size()) {
                return;
            }
            ((RA6) list2.get(i)).A00(null);
            i++;
        }
    }

    @Override // p000X.InterfaceC22245AiP
    public Integer AtQ() {
        return C0RG.A00;
    }

    @Override // p000X.C8DJ
    public Map AxG() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put(C18M.A00(432), "swipeableframe");
        return mapA0w;
    }

    @Override // p000X.InterfaceC22245AiP
    public String B9p() {
        return "SwipeableFrameGLRenderer";
    }

    @Override // p000X.InterfaceC22245AiP
    public boolean C24(C8DF c8df, long j) {
        C24750yX.A0G(c8df, 0);
        C51047Oj9 c51047Oj9 = this.A04;
        boolean zA04 = false;
        if (c51047Oj9 != null) {
            Iterator it = this.A09.iterator();
            while (it.hasNext()) {
                zA04 |= ((RA6) it.next()).A01.A04(c51047Oj9, c8df, j);
            }
        }
        return zA04;
    }

    @Override // p000X.InterfaceC55821RqH
    public void CPH(InterfaceC55820RqG interfaceC55820RqG) {
        C24750yX.A0G(interfaceC55820RqG, 0);
        C8F8 c8f8BLR = interfaceC55820RqG.BLR();
        AbstractC203549kz abstractC203549kz = AbstractC203549kz.$redex_init_class;
        if (c8f8BLR.ordinal() == 20) {
            this.A05 = ((RAO) interfaceC55820RqG).A00;
            A01();
        }
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYY(int i, int i2) {
        if (i != this.A01 || i2 != this.A00) {
            this.A01 = i;
            this.A00 = i2;
            A01();
        }
        Iterator it = this.A09.iterator();
        while (it.hasNext()) {
            ((RA6) it.next()).CYY(i, i2);
        }
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYc(InterfaceC55907Rs9 interfaceC55907Rs9) {
        C24750yX.A0G(interfaceC55907Rs9, 0);
        this.A03 = interfaceC55907Rs9;
        CallerContext callerContext = RA7.A0b;
        this.A04 = interfaceC55907Rs9.AIw(R.raw.lite_overlay_vs, R.raw.overlay_fs);
        Iterator it = this.A09.iterator();
        while (it.hasNext()) {
            ((RA6) it.next()).CYc(interfaceC55907Rs9);
        }
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYd(RectF rectF) {
        C24750yX.A0G(rectF, 0);
        RectF rectF2 = this.A07;
        if (!C24750yX.areEqual(rectF2, rectF)) {
            rectF2.set(rectF);
            A01();
        }
        Iterator it = this.A09.iterator();
        while (it.hasNext()) {
            ((RA6) it.next()).CYd(rectF);
        }
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYe() {
        Iterator it = this.A09.iterator();
        while (it.hasNext()) {
            ((RA6) it.next()).CYe();
        }
        C51047Oj9 c51047Oj9 = this.A04;
        if (c51047Oj9 != null) {
            c51047Oj9.A02();
        }
        this.A04 = null;
        this.A03 = null;
    }

    @Override // p000X.InterfaceC22245AiP
    public void CwE(InterfaceC55818RqE interfaceC55818RqE) {
    }

    @Override // p000X.C8DJ
    public void D10(InterfaceC56158Rwx interfaceC56158Rwx) {
        C8DJ c8dj;
        for (Object obj : this.A09) {
            if ((obj instanceof C8DJ) && (c8dj = (C8DJ) obj) != null) {
                c8dj.D10(interfaceC56158Rwx);
            }
        }
    }

    @Override // p000X.InterfaceC55821RqH
    public void D42(InterfaceC22205Ahf interfaceC22205Ahf) {
        this.A06 = interfaceC22205Ahf;
        if (interfaceC22205Ahf != null) {
            interfaceC22205Ahf.CmM(this, C8F8.A0C);
        }
    }

    @Override // p000X.InterfaceC22245AiP
    @Deprecated(message = "")
    public boolean D8y() {
        return false;
    }

    @Override // p000X.InterfaceC22245AiP
    public boolean isEnabled() {
        return this.A0A && this.A05 != null;
    }

    @Override // p000X.InterfaceC22339Ak0
    public void setEnabled(boolean z) {
        this.A0A = z;
    }
}
