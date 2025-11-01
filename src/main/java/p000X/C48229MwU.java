package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.musicpicker.download.MusicPickerQueryParamsInput;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* renamed from: X.MwU, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48229MwU {
    public final C48697NLb A00(Context context, FbUserSession fbUserSession, MusicPickerQueryParamsInput musicPickerQueryParamsInput, String str, String str2, String str3) {
        C58472je c58472jeA0H;
        C24750yX.A0G(fbUserSession, 0);
        String str4 = musicPickerQueryParamsInput.A03;
        ImmutableList immutableList = musicPickerQueryParamsInput.A00;
        String str5 = musicPickerQueryParamsInput.A04;
        C48697NLb c48697NLb = new C48697NLb(str, str2);
        c48697NLb.A0E = "POPULAR";
        c48697NLb.A09 = str4;
        c48697NLb.A03 = false;
        c48697NLb.A01 = immutableList;
        c48697NLb.A0A = str5;
        c48697NLb.A0C = str3;
        c48697NLb.A02 = Boolean.valueOf(musicPickerQueryParamsInput.A08);
        c48697NLb.A0D = musicPickerQueryParamsInput.A05;
        String str6 = musicPickerQueryParamsInput.A07;
        if (str6 != null) {
            c48697NLb.A0H = str6;
        }
        String str7 = musicPickerQueryParamsInput.A06;
        ImmutableList immutableList2 = musicPickerQueryParamsInput.A01;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (str7 == null) {
            if (immutableList2 != null && !immutableList2.isEmpty()) {
                C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(71);
                c58472jeA0H2.A0A("id", C18N.A0v(interfaceC90164IoA08, 36883650129954260L));
                c58472jeA0H2.A0A("type", "TAG");
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                C4GG c4ggA0e = C18N.A0e(immutableList2);
                while (c4ggA0e.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(c4ggA0e);
                    C58472je c58472jeA0H3 = AbstractC22352AkD.A0H(71);
                    c58472jeA0H3.A0A("id", strA0h);
                    c58472jeA0H3.A0A("type", "TRACK");
                    builderA0x.add((Object) c58472jeA0H3);
                }
                c58472jeA0H = AbstractC22352AkD.A0H(70);
                c58472jeA0H.A0A("type", "SECTION");
                c58472jeA0H.A0A("header_text", context.getString(2132033191));
                c58472jeA0H.A06(c58472jeA0H2, "item");
                c58472jeA0H.A0B("sub_items", builderA0x.build());
            }
            return c48697NLb;
        }
        C58472je c58472jeA0H4 = AbstractC22352AkD.A0H(71);
        c58472jeA0H4.A0A("id", C18N.A0v(interfaceC90164IoA08, 36883650129888723L));
        c58472jeA0H4.A0A("type", "TAG");
        C58472je c58472jeA0H5 = AbstractC22352AkD.A0H(71);
        c58472jeA0H5.A0A("id", str7);
        c58472jeA0H5.A0A("type", "TRACK");
        ArrayList arrayListA15 = ECG.A15(c58472jeA0H5);
        c58472jeA0H = AbstractC22352AkD.A0H(70);
        c58472jeA0H.A0A("type", "SECTION");
        c58472jeA0H.A0A("header_text", context.getString(2132033193));
        c58472jeA0H.A06(c58472jeA0H4, "item");
        c58472jeA0H.A0B("sub_items", arrayListA15);
        arrayListA0t.add(c58472jeA0H);
        c48697NLb.A0K = arrayListA0t;
        return c48697NLb;
    }
}
