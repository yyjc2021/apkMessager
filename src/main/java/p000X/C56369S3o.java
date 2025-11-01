package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.S3o */
/* loaded from: classes11.dex */
public final class C56369S3o extends AppCompatImageView implements HQ4 {
    public C273418w A00;
    public G9c A01;
    public C0K4 A02;

    @Override // p000X.HQ4
    public void D0j(G9c g9c) {
        this.A01 = g9c;
    }

    @Override // p000X.HQ4
    public void D9O(Rect rect, String str, int i, int i2, int i3) {
        List<AbstractC56263RzF> list;
        List<AbstractC56265RzH> list2;
        AbstractC57168Sha abstractC57168Sha;
        AbstractC56263RzF abstractC56263RzF;
        AbstractC56263RzF[] abstractC56263RzFArr;
        AbstractC56263RzF abstractC56263RzF2;
        List list3;
        Bitmap bitmap;
        C58367TBt c58367TBt;
        C24750yX.A0G(str, 0);
        FbUserSession fbUserSessionA0H = AbstractC36439HSu.A0H(this);
        TLH tlh = (TLH) C273418w.A0D(this.A00);
        C24750yX.A0G(fbUserSessionA0H, 0);
        C17340kF c17340kF = tlh.A02;
        SfQ sfQ = (SfQ) c17340kF.A03(str);
        if (sfQ == null) {
            Number number = (Number) AbstractC93744aC.A0h(TLH.A07, i);
            int iIntValue = number != null ? number.intValue() : 1;
            C17340kF c17340kF2 = tlh.A01;
            C2D2 c2d2 = (C2D2) c17340kF2.A03(str);
            if (c2d2 != null) {
                c58367TBt = new C58367TBt();
                c58367TBt.A00 = iIntValue;
                bitmap = (Bitmap) c2d2.A09();
            } else {
                InterfaceC77103i2 interfaceC77103i2 = (InterfaceC77103i2) C273418w.A0D(tlh.A03);
                int i4 = tlh.A00;
                Drawable drawableAlc = interfaceC77103i2.Alc(str, i4);
                if (drawableAlc != null) {
                    C2D2 c2d2A03 = ((C4KU) C273418w.A0D(tlh.A04)).A03(i4, i4);
                    Canvas canvas = new Canvas((Bitmap) c2d2A03.A09());
                    Rect rect2 = new Rect(drawableAlc.getBounds());
                    drawableAlc.setBounds(0, 0, i4, i4);
                    drawableAlc.draw(canvas);
                    drawableAlc.setBounds(rect2);
                    c17340kF2.A05(str, c2d2A03);
                    bitmap = (Bitmap) c2d2A03.A09();
                } else {
                    bitmap = null;
                }
                c58367TBt = new C58367TBt();
                c58367TBt.A00 = iIntValue;
            }
            c58367TBt.A01 = bitmap;
            int i5 = c58367TBt.A00;
            sfQ = new SfQ();
            sfQ.A00 = i5;
            sfQ.A01 = bitmap;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c17340kF.A05(str, sfQ);
        }
        setScaleType(ImageView.ScaleType.CENTER_CROP);
        setImageDrawable((Drawable) this.A02.getValue());
        C56266RzI c56266RzI = (C56266RzI) this.A02.getValue();
        if (c56266RzI != null) {
            try {
                c56266RzI.A6E(new C39076Ifn(this, 3));
                C56266RzI c56266RzI2 = (C56266RzI) this.A02.getValue();
                C24750yX.A0G(c56266RzI2, 0);
                C55P c55p = c56266RzI2.A03;
                C24750yX.A0C(c55p);
                Bitmap bitmap2 = sfQ.A01;
                if (bitmap2 != null) {
                    AbstractC57168Sha[] abstractC57168ShaArr = c55p.A05;
                    C24750yX.A0C(abstractC57168ShaArr);
                    if (8 < abstractC57168ShaArr.length && (abstractC57168Sha = abstractC57168ShaArr[8]) != null && (abstractC56263RzF = abstractC57168Sha.A02) != null && (abstractC56263RzFArr = abstractC56263RzF.A0x) != null && 0 < abstractC56263RzFArr.length && (abstractC56263RzF2 = abstractC56263RzFArr[0]) != null) {
                        int i6 = abstractC56263RzF2.A0L;
                        if (i6 < 0) {
                            throw AnonymousClass001.A0L("Not a bitmap layer");
                        }
                        C58363TBp c58363TBp = c55p.A01;
                        if (c58363TBp == null || (list3 = c58363TBp.A00) == null) {
                            throw AnonymousClass001.A0L("No bitmaps in asset");
                        }
                        Sf3 sf3 = ((C58364TBq) list3.get(i6)).A01;
                        C58364TBq c58364TBq = new C58364TBq();
                        c58364TBq.A01 = sf3;
                        c58364TBq.A00 = bitmap2;
                        list3.add(c58364TBq);
                        abstractC56263RzF2.A0L = AnonymousClass001.A05(list3);
                    }
                }
                int i7 = sfQ.A00;
                if (i7 != -1) {
                    Map map = c55p.A02;
                    if (map == null || (list = (List) map.get("bg-color")) == null || list.isEmpty()) {
                        throw AbstractC10760Rg.A04("no layers found for tag:", "bg-color");
                    }
                    for (AbstractC56263RzF abstractC56263RzF3 : list) {
                        if (abstractC56263RzF3.A0N < 0) {
                            throw AnonymousClass001.A0L("Cannot mutate layer without subscene");
                        }
                        abstractC56263RzF3.A0N = i7;
                    }
                    Map map2 = c56266RzI2.A04.A0F;
                    if (map2 != null && (list2 = (List) map2.get("bg-color")) != null) {
                        for (AbstractC56265RzH abstractC56265RzH : list2) {
                            abstractC56265RzH.A06 = null;
                            abstractC56265RzH.A08 = null;
                            if (abstractC56265RzH instanceof C6QW) {
                                try {
                                    ((C6QW) abstractC56265RzH).A0D(abstractC56265RzH.A0B);
                                } catch (C79373mT unused) {
                                }
                            }
                        }
                    }
                    c56266RzI2.Cue(c56266RzI2.A05.A03);
                }
                c56266RzI.ChI();
            } catch (IllegalAccessException e) {
                C18960nH.A0H("MontageViewerAnimatingKeyframeReactionView", "Error mutation keyframe %s", e);
            }
        }
    }

    @Override // p000X.HQ4
    public void reset() {
        this.A01 = null;
        C56266RzI c56266RzI = (C56266RzI) this.A02.getValue();
        if (c56266RzI != null) {
            c56266RzI.CoG();
            if (c56266RzI.A05.isRunning()) {
                c56266RzI.stop();
            }
        }
    }
}
