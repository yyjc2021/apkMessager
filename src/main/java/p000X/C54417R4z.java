package p000X;

import com.facebook.android.maps.model.CameraPosition;
import com.facebook.android.maps.model.LatLng;
import com.google.gson.JsonObject;
import com.mapbox.geojson.Feature;
import com.mapbox.mapboxsdk.camera.CameraUpdate;
import com.mapbox.mapboxsdk.camera.CameraUpdateFactory;
import com.mapbox.mapboxsdk.geometry.LatLngBounds;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.Projection;
import com.mapbox.mapboxsdk.style.expressions.Expression;
import com.mapbox.mapboxsdk.style.layers.LineLayer;
import com.mapbox.mapboxsdk.style.layers.Property;
import com.mapbox.mapboxsdk.style.layers.SymbolLayer;
import com.mapbox.mapboxsdk.style.sources.GeoJsonSource;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.R4z */
/* loaded from: classes10.dex */
public final class C54417R4z implements InterfaceC44620Kze, MapboxMap.OnMapClickListener {
    public C0SN A00;
    public InterfaceC44434Kwc A01;
    public PaU A02;
    public QNs A03;
    public MapboxMap A04;
    public HashMap A05;
    public InterfaceC55673Rma A06;

    public static CameraUpdate A00(C41619JkZ c41619JkZ) {
        LatLngBounds latLngBoundsBuild;
        int i;
        switch (c41619JkZ.A01) {
            case 0:
                return null;
            case 1:
                LatLng latLng = c41619JkZ.A03;
                return CameraUpdateFactory.newLatLng(latLng == null ? null : new com.mapbox.mapboxsdk.geometry.LatLng(latLng.A00, latLng.A01));
            case 2:
                int i2 = c41619JkZ.A02;
                com.facebook.android.maps.model.LatLngBounds latLngBounds = c41619JkZ.A04;
                if (latLngBounds == null) {
                    latLngBoundsBuild = null;
                } else {
                    LatLngBounds.Builder builder = new LatLngBounds.Builder();
                    LatLng latLng2 = latLngBounds.A01;
                    builder.include(latLng2 == null ? null : new com.mapbox.mapboxsdk.geometry.LatLng(latLng2.A00, latLng2.A01));
                    LatLng latLng3 = latLngBounds.A00;
                    builder.include(latLng3 == null ? null : new com.mapbox.mapboxsdk.geometry.LatLng(latLng3.A00, latLng3.A01));
                    latLngBoundsBuild = builder.build();
                }
                if (i2 <= 0) {
                    return CameraUpdateFactory.newLatLngBounds(latLngBoundsBuild, 0, 0, 0, 0);
                }
                int i3 = c41619JkZ.A02;
                return CameraUpdateFactory.newLatLngBounds(latLngBoundsBuild, i3, i3, i3, i3);
            case 3:
                throw AnonymousClass001.A0q("t21835936");
            case 4:
                LatLng latLng4 = c41619JkZ.A03;
                return CameraUpdateFactory.newLatLngZoom(latLng4 == null ? null : new com.mapbox.mapboxsdk.geometry.LatLng(latLng4.A00, latLng4.A01), c41619JkZ.A00);
            case 5:
                throw AnonymousClass001.A0q("t21835936");
            case 6:
                return new CameraUpdateFactory.ZoomUpdate(2, 0.0d);
            case 7:
                throw AnonymousClass001.A0R("x");
            case 8:
                i = 0;
                break;
            case 9:
                i = 1;
                break;
            default:
                return new CameraUpdateFactory.ZoomUpdate(3, c41619JkZ.A00);
        }
        return new CameraUpdateFactory.ZoomUpdate(i);
    }

    @Override // p000X.InterfaceC44620Kze
    public final AbstractC53782Qb4 A6a(AbstractC53782Qb4 abstractC53782Qb4) {
        throw AnonymousClass001.A0q("t21835936");
    }

    @Override // p000X.InterfaceC44620Kze
    public L0G A6b(QXI qxi) {
        MapboxMap mapboxMap = this.A04;
        R51 r51 = new R51();
        r51.A01 = 0;
        r51.A00 = 0;
        Float fValueOf = Float.valueOf(1.0f);
        r51.A03 = this;
        r51.A05 = mapboxMap;
        long j = R51.sCounter;
        R51.sCounter = 1 + j;
        String strA0W = AbstractC10760Rg.A0W("pin", j);
        r51.A08 = strA0W;
        SymbolLayer symbolLayer = new SymbolLayer(strA0W, strA0W);
        r51.A06 = symbolLayer;
        symbolLayer.setProperties(AbstractC50865Og0.A0b(Expression.get(AbstractC50865Og0.A0Z("icon")), "icon-image"), AbstractC50865Og0.A0b(Expression.format(new Expression.FormatEntry(Expression.get(AbstractC50865Og0.A0Z("title")), new Expression.FormatOption[]{Expression.FormatOption.formatTextColor(-16777216)}), Expression.formatEntry("\n"), new Expression.FormatEntry(Expression.get(AbstractC50865Og0.A0Z("subtitle")), new Expression.FormatOption[]{Expression.FormatOption.formatTextColor(-7829368)})), "text-field"), AbstractC50865Og0.A0b(Float.valueOf(10.0f), "text-size"), AbstractC50865Og0.A0b(R51.A0B, "text-font"), AbstractC50866Og1.A0d("text-halo-color", -1), AbstractC50865Og0.A0c(fValueOf, "text-halo-width"), AbstractC50865Og0.A0b("center", "text-justify"), AbstractC50865Og0.A0b("top", "text-anchor"), AbstractC50865Og0.A0c(fValueOf, "text-opacity"));
        com.mapbox.mapboxsdk.geometry.LatLng latLng = AbstractC50865Og0.A0Y(mapboxMap).target;
        r51.A07 = new GeoJsonSource(strA0W);
        r51.A02 = new LatLng(latLng.latitude, latLng.longitude);
        R51.A00(r51);
        mapboxMap.getStyle(new RGg(r51, 0));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        JKG jkg = qxi.A02;
        if (jkg != null) {
            r51.Czs(jkg);
        }
        AbstractC50866Og1.A1N(r51.A06, "center", "icon-anchor");
        Map map = qxi.A06;
        Map map2 = qxi.A05;
        JsonObject jsonObject = new JsonObject();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            jsonObject.addProperty(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
        }
        Iterator itA122 = AnonymousClass001.A12(map2);
        while (itA122.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(itA122);
            jsonObject.addProperty(AnonymousClass001.A0j(entryA132), (Boolean) entryA132.getValue());
        }
        r51.A04 = jsonObject;
        r51.D3B(qxi.A01);
        r51.A09 = qxi.A04;
        R51.A00(r51);
        R51.A00(r51);
        r51.A06.setProperties(AbstractC50865Og0.A0b(false, "icon-allow-overlap"), AbstractC50865Og0.A0b(false, "text-allow-overlap"));
        this.A05.put(r51.A08, r51);
        return r51;
    }

    @Override // p000X.InterfaceC44620Kze
    public final void A6r(InterfaceC55671RmY interfaceC55671RmY) {
        this.A04.addOnCameraIdleListener(new RGE(interfaceC55671RmY, this));
    }

    @Override // p000X.InterfaceC44620Kze
    public final void A6s(R1X r1x) {
        this.A04.addOnCameraMoveStartedListener(new RGI(this, r1x));
    }

    @Override // p000X.InterfaceC44620Kze
    public void A6x(R1X r1x) {
        this.A02.addOnDidFailLoadingMapListener(new RG4(this, r1x));
    }

    @Override // p000X.InterfaceC44620Kze
    public void A6y(R1X r1x) {
        this.A02.addOnDidFinishLoadingStyleListener(new RG5(this, r1x));
    }

    @Override // p000X.InterfaceC44620Kze
    public void A6z(R1X r1x) {
        this.A02.addOnDidFinishRenderingMapListener(new RG8(this, r1x));
    }

    @Override // p000X.InterfaceC44620Kze
    public final void A71(InterfaceC55672RmZ interfaceC55672RmZ) {
        this.A04.addOnMapClickListener(new RGQ(interfaceC55672RmZ, this));
    }

    @Override // p000X.InterfaceC44620Kze
    public void A7J(JRG jrg) {
        MapboxMap mapboxMap = this.A04;
        C53869Qhg c53869Qhg = new C53869Qhg();
        c53869Qhg.A05 = AnonymousClass001.A0t();
        int i = C53869Qhg.A06;
        C53869Qhg.A06 = i + 1;
        String strValueOf = String.valueOf(AbstractC10760Rg.A0V("polyline-", i));
        c53869Qhg.A01 = jrg.A01;
        c53869Qhg.A00 = jrg.A00;
        c53869Qhg.A02 = mapboxMap;
        LineLayer lineLayer = new LineLayer(strValueOf, strValueOf);
        lineLayer.setProperties(AbstractC50865Og0.A0b("round", "line-cap"), AbstractC50865Og0.A0c(Float.valueOf(c53869Qhg.A00), "line-width"), AbstractC50866Og1.A0d("line-color", c53869Qhg.A01), AbstractC50865Og0.A0c(C53869Qhg.A07, "line-dasharray"), AbstractC50865Og0.A0b(Property.LINE_JOIN_BEVEL, "line-join"));
        c53869Qhg.A03 = lineLayer;
        c53869Qhg.A04 = new GeoJsonSource(strValueOf);
        mapboxMap.getStyle(new RGg(c53869Qhg, 2));
        C53869Qhg.A01(c53869Qhg, jrg.A02);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC44620Kze
    public final void A8J(C41619JkZ c41619JkZ, InterfaceC44102Kr8 interfaceC44102Kr8, int i) {
        this.A04.animateCamera(A00(c41619JkZ), i, interfaceC44102Kr8 == null ? null : new RG9(interfaceC44102Kr8, this));
    }

    @Override // p000X.InterfaceC44620Kze
    public final CameraPosition Add() {
        return QSp.A00(AbstractC50865Og0.A0Y(this.A04));
    }

    @Override // p000X.InterfaceC44620Kze
    public final Integer Axr() {
        return C0RG.A01;
    }

    @Override // p000X.InterfaceC44620Kze
    public final AbstractC52733PsR B7s() {
        Projection projection = this.A04.projection;
        C51767P1k c51767P1k = new C51767P1k();
        c51767P1k.A00 = projection;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51767P1k;
    }

    @Override // p000X.InterfaceC44620Kze
    public InterfaceC44434Kwc BLe() {
        return this.A01;
    }

    @Override // p000X.InterfaceC44620Kze
    public final void Bke(C41619JkZ c41619JkZ) {
        this.A04.moveCamera(A00(c41619JkZ), null);
    }

    @Override // p000X.InterfaceC44620Kze
    public void D0z(InterfaceC50502OVt interfaceC50502OVt) {
        throw AnonymousClass001.A0q("t21835936");
    }

    @Override // p000X.InterfaceC44620Kze
    public final void D1e(boolean z) {
        this.A04.getStyle(new C54645RGh(0, this, z));
    }

    @Override // p000X.InterfaceC44620Kze
    public final void D23(C40726JPv c40726JPv) {
        throw AnonymousClass001.A0q("t21835936");
    }

    @Override // p000X.InterfaceC44620Kze
    public final void D26(InterfaceC55673Rma interfaceC55673Rma) {
        this.A06 = interfaceC55673Rma;
    }

    @Override // p000X.InterfaceC44620Kze
    public final void D28(InterfaceC55674Rmb interfaceC55674Rmb) {
        this.A04.getStyle(new C54646RGi(interfaceC55674Rmb, this, 0));
    }

    @Override // p000X.InterfaceC44620Kze
    public final void D2U(int i, int i2, int i3, int i4) {
        this.A04.setPadding(i, i2, i3, i4);
    }

    @Override // p000X.InterfaceC44620Kze
    public final void clear() {
        this.A04.clear();
    }

    @Override // com.mapbox.mapboxsdk.maps.MapboxMap.OnMapClickListener
    public boolean onMapClick(com.mapbox.mapboxsdk.geometry.LatLng latLng) {
        Feature featureA01;
        if (this.A06 == null || (featureA01 = this.A03.A01(latLng)) == null) {
            return false;
        }
        return this.A06.CDl((L0G) this.A05.get(featureA01.getStringProperty("icon")));
    }
}
