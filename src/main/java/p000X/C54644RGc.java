package p000X;

import android.content.Context;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.OnMapReadyCallback;
import com.mapbox.mapboxsdk.maps.Style;
import com.mapbox.mapboxsdk.style.expressions.Expression;
import redex.C$StoreFenceHelper;

/* renamed from: X.RGc */
/* loaded from: classes10.dex */
public final class C54644RGc implements OnMapReadyCallback {

    /* renamed from: $t */
    public final int f3202$t;
    public final Object A00;
    public final Object A01;

    public C54644RGc(Object obj, Object obj2, int i) {
        this.f3202$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // com.mapbox.mapboxsdk.maps.OnMapReadyCallback
    public final void onMapReady(MapboxMap mapboxMap) {
        int i = this.f3202$t;
        PaU paU = (PaU) this.A00;
        Object obj = this.A01;
        if (i != 0) {
            Style.Builder builder = new Style.Builder();
            String str = paU.A0C.A02;
            str.getClass();
            builder.styleUri = str;
            mapboxMap.setStyle(builder, (Style.OnStyleLoaded) null);
            mapboxMap.getStyle(new RGg(paU, 3));
            paU.A01.markerStart(19136522);
            try {
                paU.A08 = mapboxMap;
                paU.A00.setOnClickListener(new K08(4, obj, mapboxMap, paU));
                return;
            } finally {
                paU.A01.Bik(19136522);
            }
        }
        InterfaceC55675Rmc interfaceC55675Rmc = (InterfaceC55675Rmc) obj;
        C54417R4z c54417R4z = paU.A06;
        if (c54417R4z == null) {
            Context context = paU.getContext();
            c54417R4z = new C54417R4z();
            c54417R4z.A00 = new C0SN();
            c54417R4z.A05 = AnonymousClass001.A0w();
            c54417R4z.A04 = mapboxMap;
            c54417R4z.A02 = paU;
            R54 r54 = new R54();
            r54.A01 = mapboxMap.uiSettings;
            r54.A00 = paU;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c54417R4z.A01 = r54;
            QMS qms = new QMS(c54417R4z);
            Expression expressionHas = Expression.has(AbstractC50865Og0.A0Z("icon"));
            QNs qNs = new QNs();
            qNs.A02 = mapboxMap;
            qNs.A00 = context;
            qNs.A03 = expressionHas;
            qNs.A01 = qms;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c54417R4z.A03 = qNs;
            mapboxMap.addOnMapClickListener(c54417R4z);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            paU.A06 = c54417R4z;
        }
        interfaceC55675Rmc.CDj(c54417R4z);
    }
}
