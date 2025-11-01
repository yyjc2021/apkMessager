package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$drawable.C01914;
import com.facebook.p116ui.emoji.model.EmojiSet;

/* renamed from: X.1I6 */
/* loaded from: classes2.dex */
public final class C1I6 {
    public final C273418w A00 = C273518x.A00(65805);
    public final C273418w A01 = C273518x.A00(16710);

    public EmojiSet A00(EmojiSet.Metadata metadata) {
        int iA04;
        int i;
        int i2;
        C24750yX.A0G(metadata, 0);
        EnumC681738u enumC681738u = metadata.A00;
        switch (enumC681738u.ordinal()) {
            case 0:
                iA04 = ((C45761zk) C273418w.A0D(this.A01)).A04(EnumC34131dQ.A22);
                break;
            case 1:
            default:
                throw AnonymousClass001.A0T(AnonymousClass001.A0Z(enumC681738u, "Unknown emoji category: ", AnonymousClass001.A0k()));
            case 2:
                iA04 = C01914.emoji_emotions_category_40;
                break;
            case 3:
                iA04 = C01914.emoji_nature_category_40;
                break;
            case 4:
                iA04 = C01914.emoji_food_and_drink_category_40;
                break;
            case 5:
                iA04 = C01914.emoji_travel_and_places_category_40;
                break;
            case 6:
                iA04 = C01914.emoji_activity_category_40;
                break;
            case 7:
                iA04 = C01914.emoji_objects_category_40;
                break;
            case 8:
                iA04 = C01914.emoji_symbols_category_40;
                break;
            case 9:
                iA04 = C01914.emoji_flags_category_40;
                break;
        }
        switch (enumC681738u.ordinal()) {
            case 0:
                i = 2132022074;
                i2 = 2132026160;
                break;
            case 1:
            default:
                throw AnonymousClass001.A0T(AnonymousClass001.A0Z(enumC681738u, "Unknown emoji category: ", AnonymousClass001.A0k()));
            case 2:
                i = 2132022041;
                i2 = 2132026155;
                break;
            case 3:
                i = 2132022045;
                i2 = 2132026158;
                break;
            case 4:
                i = 2132022044;
                i2 = 2132026157;
                break;
            case 5:
                i = 2132022079;
                i2 = 2132026166;
                break;
            case 6:
                i = 2132022037;
                i2 = 2132026152;
                break;
            case 7:
                i = 2132022046;
                i2 = 2132026159;
                break;
            case 8:
                i = 2132022077;
                i2 = 2132026165;
                break;
            case 9:
                i = 2132022043;
                i2 = 2132026156;
                break;
        }
        return new EmojiSet(metadata, iA04, i, i2);
    }

    public void A01() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322675861245216L)) {
            return;
        }
        ((C29181Hz) this.A00.A00.get()).A00.A01();
    }
}
