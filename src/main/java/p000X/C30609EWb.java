package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.EWb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30609EWb extends LAU {
    public static final AbstractC877746t A04 = new EJV(3);
    public FbUserSession A00;
    public C0M4 A01;
    public C4LW A02;
    public List A03;

    @Override // p000X.LAU
    public /* bridge */ /* synthetic */ Object A02(Object[] objArr) {
        List[] listArr = (List[]) objArr;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        List list = this.A03;
        if (list != null && !list.isEmpty() && listArr != null) {
            for (int i = 0; i < listArr[0].size(); i++) {
                String[] strArr = {C18N.A0w(list, i)};
                List list2 = (List) listArr[0].get(i);
                arrayListA0t.add(C48162Af.A00(this.A00, A04, (C48162Af) this.A01.get(), "{\"ctr_multiply_values\" : {\"base_values\" : {\"!montage_viewer_reaction && !montage_viewer_poll\" : {\"viewed\" : \"messenger_montage_seen_sheet+1\"},\"montage_viewer_reaction\" : {\"viewed\" : \"messenger_montage_seen_sheet+50\"},\"montage_viewer_poll\" : {\"viewed\" : \"messenger_montage_seen_sheet+100\"}}},\"ctr_value_features\" : {\"messenger_montage_seen_sheet\" : \"messenger_montage_seen_sheet\", \"montage_viewer_poll\" : \"montage_viewer_poll\", \"montage_viewer_reaction\" : \"montage_viewer_reaction\"}}", list2, strArr, false, false, false).A00);
            }
        }
        return arrayListA0t;
    }

    @Override // p000X.LAU
    public /* bridge */ /* synthetic */ void A04(Object obj) {
        this.A02.onSuccess(obj);
    }
}
