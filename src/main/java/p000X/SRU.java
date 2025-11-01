package p000X;

import com.facebook.smartcapture.logging.SmartCaptureQpl;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.HashMap;

/* loaded from: classes11.dex */
public final class SRU extends AbstractC58556TRv {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;

    public final String toString() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("name", this.A00);
        mapA0w.put(Property.SYMBOL_Z_ORDER_SOURCE, this.A02);
        mapA0w.put(SmartCaptureQpl.ANNOTATION_KEY_MEDIUM, this.A03);
        mapA0w.put("keyword", this.A04);
        mapA0w.put("content", this.A05);
        mapA0w.put("id", this.A01);
        mapA0w.put("adNetworkId", this.A06);
        mapA0w.put("gclid", this.A07);
        mapA0w.put("dclid", this.A08);
        return AbstractC58556TRv.A01("aclid", this.A09, mapA0w);
    }
}
