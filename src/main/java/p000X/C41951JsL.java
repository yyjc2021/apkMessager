package p000X;

import com.facebook.messaging.montage.logging.storyevent.MessengerStoryCreationLoggerData;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.photos.editing.layer.Layer;
import java.util.ArrayList;

/* renamed from: X.JsL */
/* loaded from: classes8.dex */
public final class C41951JsL {
    public final C273418w A00 = C273318u.A00(115652);

    public static final C40974Ja4 A00(C41951JsL c41951JsL) {
        return (C40974Ja4) C273418w.A0D(c41951JsL.A00);
    }

    public static C40974Ja4 A01(C41951JsL c41951JsL, Object obj) {
        C24750yX.A0G(obj, 0);
        return A00(c41951JsL);
    }

    public static final MessengerStoryCreationLoggerData A02(C40994JaO c40994JaO, Long l, long j) {
        ArtItem artItem;
        EnumC40069Izj enumC40069Izj;
        Long lA0g;
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(c40994JaO, 1);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int size = c40994JaO.A06.size();
        for (int i = 0; i < size; i++) {
            Layer layerA01 = c40994JaO.A01(i);
            if (layerA01 != null && (artItem = layerA01.A06) != null) {
                String str = artItem.A09;
                if (str == null || (lA0g = AbstractC18180ln.A0g(str)) == null) {
                    EnumC39884IwT enumC39884IwT = artItem.A01;
                    EnumC39878IwN enumC39878IwN = artItem.A03;
                    if (enumC39884IwT != null) {
                        int iOrdinal = enumC39884IwT.ordinal();
                        if (iOrdinal == 3) {
                            enumC40069Izj = EnumC40069Izj.ADD_YOURS;
                        } else if (iOrdinal == 0) {
                            enumC40069Izj = EnumC40069Izj.POLL;
                        } else if (iOrdinal == 2) {
                            enumC40069Izj = EnumC40069Izj.MUSIC;
                        } else if (iOrdinal == 1) {
                            enumC40069Izj = EnumC40069Izj.USER;
                        } else if (iOrdinal != 4) {
                            throw C18N.A16();
                        }
                        arrayListA0t.add(enumC40069Izj);
                    } else if (enumC39878IwN == null) {
                        continue;
                    } else {
                        int iOrdinal2 = enumC39878IwN.ordinal();
                        if (iOrdinal2 == 2) {
                            enumC40069Izj = EnumC40069Izj.DATE_STICKER;
                        } else if (iOrdinal2 == 0) {
                            enumC40069Izj = EnumC40069Izj.LOCATION_STICKER;
                        } else if (iOrdinal2 == 1) {
                            enumC40069Izj = EnumC40069Izj.TIME_STICKER;
                        } else if (iOrdinal2 == 4) {
                            enumC40069Izj = EnumC40069Izj.WEATHER_STICKER;
                        } else {
                            if (iOrdinal2 != 3) {
                                throw C18N.A16();
                            }
                            enumC40069Izj = EnumC40069Izj.BATTERY_STICKER;
                        }
                        arrayListA0t.add(enumC40069Izj);
                    }
                } else {
                    arrayListA0v.add(lA0g);
                }
            }
        }
        return new MessengerStoryCreationLoggerData(l, Long.valueOf(j), arrayListA0v, arrayListA0t);
    }
}
