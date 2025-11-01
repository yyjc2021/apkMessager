package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Gj2, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35010Gj2 implements E7J {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ G4M A01;
    public final /* synthetic */ ImmutableList A02;

    public C35010Gj2(FbUserSession fbUserSession, G4M g4m, ImmutableList immutableList) {
        this.A01 = g4m;
        this.A00 = fbUserSession;
        this.A02 = immutableList;
    }

    @Override // p000X.E7J
    public void BvH(SharedMedia sharedMedia) {
        G4M g4m = this.A01;
        HTL htl = g4m.A01;
        Context context = g4m.A00;
        htl.A12(g4m.A02).A01(this.A00, FND.A21, "thread_settings_row");
        C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        ImmutableList immutableList = this.A02;
        C24750yX.A0F(immutableList);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((C32684FWa) it.next()).A02);
        }
        ImmutableList immutableListA02 = C1C4.A02(builderA0x, arrayListA1R);
        String str = sharedMedia.A06;
        int iIndexOf = immutableListA02.indexOf(str);
        N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.bloks.bmc.ccg.photo_viewer");
        if (str == null) {
            str = "";
        }
        n3iA0D.A01(str, AbstractC50862Ofx.A00(39));
        n3iA0D.A01(immutableListA02, "photo_id_list");
        n3iA0D.A01(String.valueOf(sharedMedia.A03.A0F), "photo_url");
        n3iA0D.A01(Integer.valueOf(iIndexOf), "initial_index");
        AbstractC165607oQ.A1F(context, c44827L7jA06, n3iA0D);
    }
}
