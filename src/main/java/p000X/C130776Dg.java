package p000X;

import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.threadview.model.attribution.AttributionApp;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.model.photo.RefreshableMedia;

/* renamed from: X.6Dg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130776Dg {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public MediaResource A06;
    public AttributionApp A07;
    public RefreshableMedia A08;
    public Float A09;
    public Integer A0A;
    public Integer A0B;
    public Integer A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;

    public C130776Dg(Photo photo) {
        this.A09 = photo.A09;
        this.A07 = photo.A07;
        this.A05 = photo.A05;
        this.A0I = photo.A0I;
        this.A0A = photo.A0A;
        this.A0B = photo.A0B;
        this.A0D = photo.A0D;
        this.A00 = photo.A00;
        this.A0J = photo.A0J;
        this.A0K = photo.A0K;
        this.A0L = photo.A0L;
        this.A0M = photo.A0M;
        this.A0E = photo.A0E;
        this.A0F = photo.A0F;
        this.A01 = photo.A01;
        this.A0G = photo.A0G;
        this.A02 = photo.A02;
        this.A08 = photo.A08;
        this.A0C = photo.A0C;
        this.A03 = photo.A03;
        this.A0H = photo.A0H;
        this.A04 = photo.A04;
        this.A06 = photo.A06;
    }

    public void A00(String str) {
        this.A0D = str;
        if (str != null) {
            return;
        }
        C2N6.A07(str, "id");
        throw C0RU.createAndThrow();
    }

    public void A01(String str) {
        this.A0G = str;
        if (str != null) {
            return;
        }
        C2N6.A07(str, "photoUri");
        throw C0RU.createAndThrow();
    }

    public C130776Dg() {
        this.A0D = "";
        this.A0F = "";
        this.A0G = "";
        this.A0H = "";
    }
}
