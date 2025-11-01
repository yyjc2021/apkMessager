package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;

/* loaded from: classes5.dex */
public final class AK3 implements InterfaceC30112E8y {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public InterfaceC22132AgI A03;
    public C1726984r A04;
    public String A05;
    public String A06;

    @Override // p000X.InterfaceC30112E8y
    public /* bridge */ /* synthetic */ ListenableFuture DCL(Object obj) {
        String str = (String) obj;
        C84783ws c64352vo = new C64352vo(134);
        InterfaceC22132AgI interfaceC22132AgI = this.A03;
        FbUserSession fbUserSession = this.A02;
        C58472je c58472je = new C58472je(61);
        if (Platform.stringIsNullOrEmpty(str)) {
            str = "";
        }
        c58472je.A0A("query", str);
        c58472je.A0A("query_type", "SEARCH");
        c58472je.A0A("search_interface", this.A06);
        c58472je.A0A("filter_type", this.A05);
        c58472je.A09("num", 15);
        c58472je.A0B("result_types", ImmutableList.m411of((Object) "STICKER"));
        C58472je c58472je2 = new C58472je(59);
        c58472je2.A0B("type", AbstractC205119oD.A00);
        Integer numValueOf = Integer.valueOf(this.A00);
        c58472je2.A09(Property.ICON_TEXT_FIT_HEIGHT, numValueOf);
        c58472je.A0B("app_icon_params", ImmutableList.m411of((Object) c58472je2));
        c58472je.A0A("group_by", "UNGROUPED");
        c58472je.A0A("group_id", null);
        C58472je c58472je3 = new C58472je(65);
        Object obj2 = AbstractC205119oD.A01.get(C9YF.A03);
        if (obj2 == null) {
            throw AnonymousClass001.A0P("Media type can't be null.");
        }
        c58472je3.A0B("type", (ImmutableList) obj2);
        c58472je3.A09(Property.ICON_TEXT_FIT_HEIGHT, numValueOf);
        c58472je.A0B("media_params", ImmutableList.m411of((Object) c58472je3));
        interfaceC22132AgI.A5Q(c58472je);
        c64352vo.A02(c58472je, "request");
        C84793wt c84793wtAdA = interfaceC22132AgI.AdA(c64352vo);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c84793wtAdA, 195771409088126L);
        return C2AA.A01(this.A04, c1obA02.A03(c84793wtAdA));
    }
}
