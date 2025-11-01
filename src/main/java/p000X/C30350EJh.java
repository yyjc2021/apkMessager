package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* renamed from: X.EJh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30350EJh extends LAU {
    public static final AbstractC877746t A05 = new EJV(4);
    public String A00;
    public final FbUserSession A01;
    public final C0M4 A02 = C271918d.A00(16761);
    public final C4LW A03;
    public final Context A04;

    public C30350EJh(Context context, FbUserSession fbUserSession, C4LW c4lw, String str) {
        this.A01 = fbUserSession;
        this.A04 = context;
        this.A03 = c4lw;
        this.A00 = str;
    }

    @Override // p000X.LAU
    public /* bridge */ /* synthetic */ Object A02(Object[] objArr) {
        List[] listArr = (List[]) objArr;
        String str = this.A00;
        String[] strArr = str != null ? new String[]{str} : null;
        List list = listArr[0];
        AbstractC877746t abstractC877746t = A05;
        if (strArr == null) {
            strArr = new String[0];
        }
        return C48162Af.A00(this.A01, abstractC877746t, (C48162Af) this.A02.get(), "{\"ctr_multiply_values\" : {\"base_values\" : {\"!montage_viewer_reaction && !montage_viewer_poll\" : {\"viewed\" : \"messenger_montage_seen_sheet+1\"},\"montage_viewer_reaction\" : {\"viewed\" : \"messenger_montage_seen_sheet+50\"},\"montage_viewer_poll\" : {\"viewed\" : \"messenger_montage_seen_sheet+100\"}}},\"ctr_value_features\" : {\"messenger_montage_seen_sheet\" : \"messenger_montage_seen_sheet\", \"montage_viewer_poll\" : \"montage_viewer_poll\", \"montage_viewer_reaction\" : \"montage_viewer_reaction\"}}", list, strArr, false, false, false).A00;
    }

    @Override // p000X.LAU
    public /* bridge */ /* synthetic */ void A04(Object obj) {
        this.A03.onSuccess(obj);
    }
}
