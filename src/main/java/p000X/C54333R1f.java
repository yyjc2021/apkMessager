package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import java.lang.ref.Reference;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Set;

/* renamed from: X.R1f, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54333R1f implements OXY {
    public int A00;
    public final Set A01 = AnonymousClass001.A0x();

    static {
        C24750yX.A0C(C54333R1f.class.getName());
    }

    @Override // p000X.OXY
    public ImmutableMap And(FbUserSession fbUserSession) {
        MapboxMap mapboxMap;
        C24750yX.A0G(fbUserSession, 0);
        if (C18N.A1V(C1DO.A0A, C1CO.A03(), 72343857903380714L)) {
            return null;
        }
        ImmutableMap.Builder builderA15 = ECF.A15();
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            if (reference == null || (mapboxMap = (MapboxMap) reference.get()) == null) {
                it.remove();
            } else {
                LinkedList linkedListA00 = QUJ.A00(mapboxMap, QUJ.A00);
                linkedListA00.add(C18N.A0x(Locale.US, "zoom: %f, lat: %f, lon: %f", Arrays.copyOf(new Object[]{Double.valueOf(AbstractC50865Og0.A0Y(mapboxMap).zoom), Double.valueOf(AbstractC50865Og0.A0Y(mapboxMap).target.latitude), Double.valueOf(AbstractC50865Og0.A0Y(mapboxMap).target.longitude)}, 3)));
                builderA15.put(AbstractC10760Rg.A0V("midgard_layers map", this.A00), TextUtils.join("\n", linkedListA00));
                Iterator it2 = linkedListA00.iterator();
                while (it2.hasNext()) {
                    it2.next();
                }
                this.A00++;
            }
        }
        return builderA15.build();
    }

    @Override // p000X.OXY
    public ImmutableMap Ane() {
        return RegularImmutableMap.A03;
    }

    @Override // p000X.OXY
    public String getName() {
        return "midgard_layers";
    }
}
