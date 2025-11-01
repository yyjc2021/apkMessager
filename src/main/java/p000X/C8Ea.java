package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.8Ea, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8Ea {
    public Boolean A00;
    public String A01;
    public final C273418w A02 = C273518x.A00(131141);
    public final Context A03;

    public C8Ea() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A03 = contextA00;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0054 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A00(C9Z9 c9z9, boolean z) throws ClassNotFoundException {
        long j;
        long j2;
        boolean zBooleanValue;
        C24750yX.A0G(c9z9, 0);
        if (c9z9 != C9Z9.A03) {
            C1BN.A0A();
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            switch (c9z9.ordinal()) {
                case 2:
                    Boolean bool = this.A00;
                    if (bool != null) {
                        return bool.booleanValue();
                    }
                    if ("messenger_rtc".equals(this.A01)) {
                        return ((MobileConfigUnsafeContext) interfaceC90164IoA08).AcE(C1DO.A0A, 36313587710500254L, z);
                    }
                    Boolean bool2 = A0G.A00;
                    return (bool2 != null && bool2.booleanValue()) || C273418w.A0D(this.A02) == C02P.A0D;
                case 4:
                    j2 = 36322869134773702L;
                    return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac5(j2, z);
                case 5:
                case 14:
                    if (C273418w.A0D(this.A02) != C02P.A0D) {
                        return false;
                    }
                    Context context = this.A03;
                    Boolean bool3 = A0G.A01;
                    if (bool3 == null) {
                        Boolean boolValueOf = A0G.A02;
                        if (boolValueOf == null) {
                            boolValueOf = Boolean.valueOf(AbstractC205059o7.A00(context, false));
                            A0G.A02 = boolValueOf;
                        }
                        if (boolValueOf.booleanValue()) {
                            AbstractC52933Pvv.A00(context, false);
                        }
                        bool3 = false;
                        A0G.A01 = bool3;
                    }
                    zBooleanValue = bool3.booleanValue();
                    return !zBooleanValue;
                case 6:
                case 9:
                case 25:
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                case 182:
                    break;
                case 11:
                case 23:
                    return false;
                case 12:
                    j = 36314884790559783L;
                    return C18N.A1X(interfaceC90164IoA08, j);
                case 15:
                    j = 36317075223883789L;
                    return C18N.A1X(interfaceC90164IoA08, j);
                case 16:
                    return C1Vd.A00(AbstractC204449n3.A00, interfaceC90164IoA08, 0) >= 55;
                case 17:
                    j = 36318552692635592L;
                    return C18N.A1X(interfaceC90164IoA08, j);
                case 18:
                    j = 36318552692701129L;
                    return C18N.A1X(interfaceC90164IoA08, j);
                case 30:
                    j = 36316916310159269L;
                    return C18N.A1X(interfaceC90164IoA08, j);
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    j2 = 36322611436735651L;
                    return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac5(j2, z);
                case 36:
                    j2 = 36322611436801188L;
                    return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac5(j2, z);
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    j2 = 36322611436866725L;
                    return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac5(j2, z);
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    j2 = 36322611436932262L;
                    return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac5(j2, z);
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    j2 = 36322611436997799L;
                    return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac5(j2, z);
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                    j2 = 36320657226678923L;
                    return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac5(j2, z);
                case 44:
                    j2 = 36320657226809997L;
                    return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac5(j2, z);
                case 45:
                    j2 = 36320657226744460L;
                    return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac5(j2, z);
                case 46:
                    j2 = 36320657226941071L;
                    return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac5(j2, z);
                case 47:
                    j2 = 36320657227006608L;
                    return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac5(j2, z);
                case 53:
                    C0M4 c0m4 = this.A02.A00;
                    if (c0m4.get() == C02P.A0D) {
                        return false;
                    }
                    if (c0m4.get() == C02P.A0Q) {
                        j2 = 36322851954904512L;
                        return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac5(j2, z);
                    }
                    break;
                case 59:
                    j2 = 36319514766622074L;
                    return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac5(j2, z);
                case 61:
                    j2 = 36325832662211364L;
                    return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac5(j2, z);
                case 70:
                    C0M4 c0m42 = this.A02.A00;
                    if (c0m42.get() == C02P.A0D) {
                        j = 36318398073812819L;
                    } else {
                        if (c0m42.get() != C02P.A0Q) {
                            return false;
                        }
                        j = 36318398073878356L;
                    }
                    return C18N.A1X(interfaceC90164IoA08, j);
                case 149:
                    j = 36319287132044461L;
                    return C18N.A1X(interfaceC90164IoA08, j);
                case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                    j = 36319377326357796L;
                    return C18N.A1X(interfaceC90164IoA08, j);
                case 151:
                    j = 36321670838896602L;
                    return C18N.A1X(interfaceC90164IoA08, j);
                case 152:
                    j = 36321692313733115L;
                    return C18N.A1X(interfaceC90164IoA08, j);
                case 153:
                    j = 36319514766097781L;
                    return C18N.A1X(interfaceC90164IoA08, j);
                case 154:
                    j2 = 36319514766163318L;
                    return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac5(j2, z);
                case 158:
                    j2 = 36319514766359927L;
                    return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac5(j2, z);
                case 160:
                    j2 = 36319514766425464L;
                    return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac5(j2, z);
                case 161:
                    j2 = 36319514766491001L;
                    return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac5(j2, z);
                case 166:
                    j2 = 36319514767015291L;
                    return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac5(j2, z);
                case 175:
                    j = 36319514765507956L;
                    return C18N.A1X(interfaceC90164IoA08, j);
                case 177:
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                    if (mobileConfigUnsafeContext.AcD(C1DO.A0A, 36313587710500254L)) {
                        return false;
                    }
                    zBooleanValue = mobileConfigUnsafeContext.Ac4(36318552693028810L);
                    if (!zBooleanValue) {
                    }
                    break;
                case 180:
                    j = 36322916379479579L;
                    return C18N.A1X(interfaceC90164IoA08, j);
                case 181:
                    j = 36322916379545116L;
                    return C18N.A1X(interfaceC90164IoA08, j);
            }
        }
        return z;
    }
}
