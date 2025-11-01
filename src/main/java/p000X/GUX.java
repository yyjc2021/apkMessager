package p000X;

import android.location.Geocoder;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class GUX implements Geocoder.GeocodeListener {
    public final /* synthetic */ double A00;
    public final /* synthetic */ double A01;
    public final /* synthetic */ C32133EzX A02;
    public final /* synthetic */ Function1 A03;
    public final /* synthetic */ Function1 A04;

    public GUX(C32133EzX c32133EzX, Function1 function1, Function1 function12, double d, double d2) {
        this.A04 = function1;
        this.A02 = c32133EzX;
        this.A00 = d;
        this.A01 = d2;
        this.A03 = function12;
    }

    @Override // android.location.Geocoder.GeocodeListener
    public void onError(String str) {
        this.A03.invoke(ECF.A1I(str));
    }

    @Override // android.location.Geocoder.GeocodeListener
    public void onGeocode(List list) {
        C24750yX.A0G(list, 0);
        if (list.isEmpty()) {
            return;
        }
        this.A04.invoke(C32133EzX.A00(this.A02, list, this.A00, this.A01));
    }
}
