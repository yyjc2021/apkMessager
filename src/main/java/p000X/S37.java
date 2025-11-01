package p000X;

import android.graphics.Paint;
import android.text.TextPaint;

/* loaded from: classes11.dex */
public final class S37 extends TextPaint {
    public int A00;
    public C58449TGk A01;
    public TGU A02;
    public TVs A03;
    public U9C A04;
    public SZ6 A05;

    private final U9C A00() {
        U9C u9c = this.A04;
        if (u9c != null) {
            return u9c;
        }
        C58656TaT c58656TaT = new C58656TaT();
        c58656TaT.A01 = this;
        c58656TaT.A00 = 3;
        this.A04 = c58656TaT;
        return c58656TaT;
    }

    public final void A01(int i) {
        if (i != this.A00) {
            A00().Cwg(i);
            this.A00 = i;
        }
    }

    public final void A02(long j) {
        TVs tVs = this.A03;
        if ((tVs == null || tVs.A00 != j) && j != 16) {
            this.A03 = new TVs(j);
            setColor(TSS.A01(j));
            setShader(null);
        }
    }

    public final void A03(C58449TGk c58449TGk) {
        if (c58449TGk == null || C24750yX.areEqual(this.A01, c58449TGk)) {
            return;
        }
        this.A01 = c58449TGk;
        if (c58449TGk.equals(C58449TGk.A03)) {
            clearShadowLayer();
            return;
        }
        C58449TGk c58449TGk2 = this.A01;
        float f = c58449TGk2.A00;
        if (f == 0.0f) {
            f = Float.MIN_VALUE;
        }
        long j = c58449TGk2.A02;
        setShadowLayer(f, AbstractC36440HSv.A00(j), AbstractC56224RyX.A03(j), TSS.A01(c58449TGk2.A01));
    }

    public final void A04(SZ6 sz6) {
        if (sz6 == null || C24750yX.areEqual(this.A05, sz6)) {
            return;
        }
        this.A05 = sz6;
        if (sz6.equals(C56430S6d.A00)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (!(sz6 instanceof C56429S6c)) {
            throw C18N.A16();
        }
        AbstractC36435HSq.A1Q(((C58656TaT) A00()).A01);
        C56429S6c c56429S6c = (C56429S6c) sz6;
        ((C58656TaT) A00()).A01.setStrokeWidth(c56429S6c.A01);
        ((C58656TaT) A00()).A01.setStrokeMiter(c56429S6c.A00);
        ((C58656TaT) A00()).A01.setStrokeJoin(Paint.Join.MITER);
        ((C58656TaT) A00()).A01.setStrokeCap(c56429S6c.A02 == 2 ? Paint.Cap.SQUARE : Paint.Cap.BUTT);
        ((C58656TaT) A00()).A01.setPathEffect(null);
    }

    public final void A05(TGU tgu) {
        if (tgu == null || C24750yX.areEqual(this.A02, tgu)) {
            return;
        }
        this.A02 = tgu;
        TGU tgu2 = TGU.A03;
        int i = tgu.A00;
        setUnderlineText(AnonymousClass001.A1P(tgu2.A00 | i, i));
        TGU tgu3 = this.A02;
        TGU tgu4 = TGU.A01;
        int i2 = tgu3.A00;
        setStrikeThruText(AnonymousClass001.A1P(tgu4.A00 | i2, i2));
    }
}
