package p000X;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.media.MediaPlayer;
import android.util.SparseArray;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.6QR, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6QR {
    public SparseArray A02;
    public C6QS A03;
    public C6QT A04;
    public Set A05;
    public Paint A07;
    public PorterDuffXfermode A08;
    public PorterDuffXfermode A09;
    public PorterDuffXfermode A0A;
    public final RectF A0C;
    public final C55P A0D;
    public final AbstractC57168Sha A0E;
    public final Map A0F;
    public final RectF[] A0G;
    public final Matrix A0B = new Matrix();
    public int A01 = 0;
    public float A00 = 1.0f;
    public boolean A06 = false;

    public C6QR(C55P c55p) {
        int i = 0;
        this.A0D = c55p;
        AbstractC57168Sha[] abstractC57168ShaArr = c55p.A05;
        AbstractC57168Sha abstractC57168Sha = abstractC57168ShaArr[c55p.A00];
        this.A0E = abstractC57168Sha;
        C6QS c6qs = new C6QS();
        this.A03 = c6qs;
        for (AbstractC57168Sha abstractC57168Sha2 : abstractC57168ShaArr) {
            A00(abstractC57168Sha2.A02, c6qs);
        }
        this.A04 = new C6QT();
        Sf3 sf3 = abstractC57168Sha.A03;
        this.A0C = new RectF(0.0f, 0.0f, sf3.A01, sf3.A00);
        this.A0G = new RectF[2];
        while (true) {
            RectF[] rectFArr = this.A0G;
            if (i >= 2) {
                break;
            }
            rectFArr[i] = new RectF();
            i++;
        }
        this.A0F = this.A0D.A02 != null ? new HashMap() : null;
    }

    public static void A00(AbstractC56263RzF abstractC56263RzF, C6QS c6qs) {
        C7Se c7Se = abstractC56263RzF.A0V;
        if (c7Se != null) {
            C58928TfB c58928TfB = c7Se.A08;
            if (c58928TfB != null) {
                c6qs.A03 = Math.max(c6qs.A03, c58928TfB.A01.length);
            }
            C7JD c7jd = c7Se.A03;
            if (c7jd != null) {
                c6qs.A03 = Math.max(c6qs.A03, ((C58928TfB[]) c7jd.A00)[0].A01.length);
            }
            C56268RzK c56268RzK = c7Se.A01;
            if (c56268RzK != null) {
                c6qs.A00 = Math.max(c6qs.A00, c56268RzK.A01.length);
            }
            C7JD c7jd2 = c7Se.A02;
            if (c7jd2 != null) {
                c6qs.A00 = Math.max(c6qs.A00, ((C56268RzK[]) c7jd2.A00)[0].A01.length);
            }
        }
        C158697cP c158697cP = abstractC56263RzF.A0f;
        if (c158697cP != null) {
            c6qs.A01 = Math.max(c6qs.A01, c158697cP.A02.length);
            c6qs.A02 = Math.max(c6qs.A02, c158697cP.A03.length);
        }
        C7JD c7jd3 = abstractC56263RzF.A0a;
        if (c7jd3 != null) {
            for (C158697cP c158697cP2 : (C158697cP[]) c7jd3.A00) {
                c6qs.A01 = Math.max(c6qs.A01, c158697cP2.A02.length);
                c6qs.A02 = Math.max(c6qs.A02, c158697cP2.A03.length);
            }
        }
        C158697cP c158697cP3 = abstractC56263RzF.A0e;
        if (c158697cP3 != null) {
            c6qs.A01 = Math.max(c6qs.A01, c158697cP3.A02.length);
            c6qs.A02 = Math.max(c6qs.A02, c158697cP3.A03.length);
        }
        C7JD c7jd4 = abstractC56263RzF.A0Y;
        if (c7jd4 != null) {
            for (C158697cP c158697cP4 : (C158697cP[]) c7jd4.A00) {
                c6qs.A01 = Math.max(c6qs.A01, c158697cP4.A02.length);
                c6qs.A02 = Math.max(c6qs.A02, c158697cP4.A03.length);
            }
        }
        AbstractC56263RzF abstractC56263RzF2 = abstractC56263RzF.A0W;
        if (abstractC56263RzF2 != null) {
            A00(abstractC56263RzF2, c6qs);
            return;
        }
        AbstractC56263RzF[] abstractC56263RzFArr = abstractC56263RzF.A0x;
        if (abstractC56263RzFArr != null) {
            for (AbstractC56263RzF abstractC56263RzF3 : abstractC56263RzFArr) {
                A00(abstractC56263RzF3, c6qs);
            }
        }
    }

    public Paint A01(PorterDuff.Mode mode) {
        PorterDuffXfermode porterDuffXfermode;
        Paint paint = this.A07;
        if (paint == null) {
            paint = new Paint(1);
            this.A07 = paint;
        }
        if (mode == null) {
            paint.setXfermode(null);
        } else {
            int i = C7W1.A00[mode.ordinal()];
            if (i == 1) {
                porterDuffXfermode = this.A09;
                if (porterDuffXfermode == null) {
                    porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
                    this.A09 = porterDuffXfermode;
                }
            } else if (i == 2) {
                porterDuffXfermode = this.A0A;
                if (porterDuffXfermode == null) {
                    porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
                    this.A0A = porterDuffXfermode;
                }
            } else if (i == 3) {
                porterDuffXfermode = this.A08;
                if (porterDuffXfermode == null) {
                    porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
                    this.A08 = porterDuffXfermode;
                }
            }
            this.A07.setXfermode(porterDuffXfermode);
        }
        return this.A07;
    }

    public C58364TBq A02(int i) {
        List list;
        C55P c55p = this.A0D;
        C58363TBp c58363TBp = c55p.A01;
        if (c58363TBp == null || (list = c58363TBp.A00) == null) {
            throw new C79373mT("no assets/bitmaps in the document");
        }
        if (i < 0 || i >= list.size()) {
            throw new C79373mT("index out of range");
        }
        return (C58364TBq) c55p.A01.A00.get(i);
    }

    public void A03(int i) throws IllegalStateException {
        MediaPlayer mediaPlayer;
        this.A01 = i;
        Set<C7JF> set = this.A05;
        if (set != null) {
            for (C7JF c7jf : set) {
                if (i == 2 && (mediaPlayer = c7jf.A00) != null && mediaPlayer.isPlaying()) {
                    c7jf.A00.pause();
                }
            }
        }
    }
}
