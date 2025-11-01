package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.mapbox.mapboxsdk.style.layers.Property;

/* loaded from: classes7.dex */
public final class GA2 {
    public boolean A00;
    public final C273418w A02 = AbstractC165607oQ.A0L();
    public final C273418w A01 = C273518x.A00(99992);

    public final void A00(FbUserSession fbUserSession, EnumC35341fo enumC35341fo, String str, String str2) {
        C24750yX.A0H(fbUserSession, 0, str);
        this.A00 = false;
        C0M4 c0m4 = this.A02.A00;
        C18N.A0W(c0m4).markerStart(231283107, "folder_list_types", enumC35341fo.name());
        C18N.A0W(c0m4).markerAnnotate(231283107, "group_id", str);
        C18N.A0W(c0m4).markerAnnotate(231283107, Property.SYMBOL_Z_ORDER_SOURCE, str2);
        C32139Ezf c32139Ezf = (C32139Ezf) C273418w.A0D(this.A01);
        c32139Ezf.A09(231281153);
        ECI.A1O(c32139Ezf);
        c32139Ezf.A0Q("channel_list", 16, C273418w.A00(c32139Ezf.A00));
        AbstractC63092tJ.A05(c32139Ezf, "channel_list", "thread_list");
        c32139Ezf.A0V("group_id", str);
        c32139Ezf.A0V(Property.SYMBOL_Z_ORDER_SOURCE, str2);
    }
}
