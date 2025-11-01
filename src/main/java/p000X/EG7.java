package p000X;

import com.mapbox.mapboxsdk.C0424R;

/* loaded from: classes7.dex */
public final class EG7 {
    /* JADX WARN: Code restructure failed: missing block: B:135:0x008e, code lost:
    
        if (p000X.AbstractC18130li.A0V(r2, "ai", false) != false) goto L136;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final FN9 A00(InterfaceC36423HSd interfaceC36423HSd) {
        if (interfaceC36423HSd != null) {
            if (interfaceC36423HSd instanceof ELV) {
                String str = ((ELV) interfaceC36423HSd).A00;
                if (AbstractC18130li.A0V(str, "contact_and_group", false)) {
                    return FN9.A0X;
                }
                if (AbstractC18130li.A0V(str, "message_search_see_more", false)) {
                    return FN9.A0U;
                }
                if (AbstractC18130li.A0V(str, "message_search", false)) {
                    return FN9.A0T;
                }
                if (AbstractC18130li.A0V(str, "page_and_game", false)) {
                    return FN9.A0S;
                }
                if (AbstractC18130li.A0V(str, "non_contact", false)) {
                    return FN9.A0W;
                }
                if (AbstractC18130li.A0V(str, "community_messaging_thread", false)) {
                    return FN9.A07;
                }
                if (AbstractC18130li.A0V(str, "channel", false)) {
                    return FN9.A06;
                }
                if (AbstractC18130li.A0V(str, "communities", false)) {
                    return FN9.A0a;
                }
                if (!AbstractC18130li.A0V(str, "Media", false)) {
                    if (AbstractC18130li.A0V(str, "ai_typeahead", false)) {
                        return FN9.A0F;
                    }
                }
                return FN9.A0C;
            }
            if (interfaceC36423HSd instanceof EL0) {
                AbstractC33292Fn8 abstractC33292Fn8 = AbstractC33292Fn8.$redex_init_class;
                switch (((EL0) interfaceC36423HSd).ordinal()) {
                    case 1:
                    case 3:
                        return FN9.A0P;
                    case 2:
                        return FN9.A0H;
                    case 4:
                        return FN9.A0J;
                    case 5:
                        return FN9.A0O;
                    case 6:
                        return FN9.A0B;
                    case 7:
                        return FN9.A03;
                    case 8:
                        return FN9.A05;
                    case 9:
                        return FN9.A0Q;
                    case 10:
                        return FN9.A0N;
                    case 12:
                        return FN9.A0K;
                    case 13:
                        return FN9.A0I;
                    case 14:
                        return FN9.A0M;
                    case 18:
                        return FN9.A0D;
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                        return FN9.A0R;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                        return FN9.A0C;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                        return FN9.A08;
                    case 52:
                        return FN9.A0E;
                }
            }
        }
        return FN9.A0b;
    }

    public final FN9 A01(C51b c51b, InterfaceC36423HSd interfaceC36423HSd) {
        if (interfaceC36423HSd != null) {
            if (!(interfaceC36423HSd instanceof ELV)) {
                if (interfaceC36423HSd instanceof EL0) {
                    AbstractC33292Fn8 abstractC33292Fn8 = AbstractC33292Fn8.$redex_init_class;
                    switch (((EL0) interfaceC36423HSd).ordinal()) {
                        case 7:
                        case 9:
                            return FN9.A03;
                        case 8:
                            return FN9.A05;
                        case 14:
                            return FN9.A0M;
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                        case 34:
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                            switch (c51b.ordinal()) {
                                case 0:
                                case 3:
                                case 6:
                                case 7:
                                case 19:
                                case 20:
                                case 21:
                                case 22:
                                    return FN9.A07;
                                case 2:
                                    return FN9.A0W;
                                case 8:
                                    return FN9.A0S;
                                case 27:
                                    return FN9.A0C;
                            }
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                            return FN9.A04;
                    }
                }
            }
            return A00(interfaceC36423HSd);
        }
        return FN9.A0b;
    }
}
