package p000X;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.6LX */
/* loaded from: classes4.dex */
public final class C6LX {
    public long A00;
    public Uri A01;
    public C6LY A02;
    public C6LZ A03;
    public C132476La A04;
    public C132486Lb A05;
    public C132526Lf A06;
    public ImmutableList A07;
    public Object A08;
    public String A09;
    public String A0A;
    public String A0B;
    public List A0C;

    /* JADX WARN: Type inference failed for: r1v1, types: [X.6LZ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.6LZ] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    public C6LX(C6LV c6lv) {
        ?? c6lz;
        this();
        C7AR c7ar = c6lv.A00;
        C6LY c6ly = new C6LY();
        c6ly.A01 = c7ar.A01;
        c6ly.A00 = c7ar.A00;
        c6ly.A04 = c7ar.A04;
        c6ly.A03 = c7ar.A03;
        c6ly.A05 = c7ar.A05;
        c6ly.A02 = c7ar.A02;
        this.A02 = c6ly;
        this.A0A = c6lv.A07;
        this.A06 = c6lv.A06;
        this.A04 = new C132476La(c6lv.A02);
        this.A05 = c6lv.A05;
        C132496Lc c132496Lc = c6lv.A03;
        if (c132496Lc != null) {
            this.A09 = c132496Lc.A05;
            this.A0B = c132496Lc.A06;
            this.A01 = c132496Lc.A01;
            this.A0C = c132496Lc.A07;
            this.A07 = c132496Lc.A03;
            this.A08 = c132496Lc.A04;
            QQA qqa = c132496Lc.A02;
            if (qqa != null) {
                C6LZ c6lz2 = new C6LZ();
                c6lz.A03 = qqa.A05;
                c6lz.A00 = qqa.A00;
                c6lz.A02 = qqa.A03;
                c6lz.A05 = qqa.A08;
                c6lz.A06 = qqa.A09;
                c6lz.A04 = qqa.A07;
                c6lz.A01 = qqa.A01;
                c6lz.A07 = qqa.A0A;
                c6lz = c6lz2;
            } else {
                c6lz = new C6LZ();
            }
            this.A03 = c6lz;
            this.A00 = c132496Lc.A00;
        }
    }

    public C6LV A00() {
        C132496Lc c132496Lc;
        C6LZ c6lz = this.A03;
        if (c6lz.A00 != null && c6lz.A03 == null) {
            AbstractC116205dI.A06(false);
            throw C0RU.createAndThrow();
        }
        Uri uri = this.A01;
        if (uri != null) {
            String str = this.A0B;
            c132496Lc = new C132496Lc(uri, c6lz.A03 != null ? new QQA(c6lz) : null, this.A07, this.A08, str, this.A09, this.A0C, this.A00);
        } else {
            c132496Lc = null;
        }
        C6LV c6lv = C6LV.A08;
        String str2 = this.A0A;
        if (str2 == null) {
            str2 = "";
        }
        C132506Ld c132506Ld = new C132506Ld(this.A02);
        C132516Le c132516Le = new C132516Le(this.A04);
        C132526Lf c132526Lf = this.A06;
        if (c132526Lf == null) {
            c132526Lf = C132526Lf.A0Y;
        }
        return new C6LV(c132506Ld, c132516Le, c132496Lc, this.A05, c132526Lf, str2);
    }

    public void A01(String str) {
        if (str != null) {
            this.A0A = str;
        } else {
            AbstractC116205dI.A01(str);
            throw C0RU.createAndThrow();
        }
    }

    public C6LX() {
        this.A02 = new C6LY();
        this.A03 = new C6LZ();
        this.A0C = Collections.emptyList();
        this.A07 = ImmutableList.m410of();
        this.A04 = new C132476La();
        this.A05 = C132486Lb.A00;
        this.A00 = -9223372036854775807L;
    }
}
