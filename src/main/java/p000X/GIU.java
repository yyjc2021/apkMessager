package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes7.dex */
public final class GIU {
    public Context A00;
    public FRXParams A01;
    public String A02;

    public static final ArrayList A00(ImmutableList immutableList) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            String str = AbstractC93734aB.A0h(c4ggA0e).A1f;
            if (str != null) {
                arrayListA0t.add(str);
            }
        }
        return arrayListA0t;
    }

    public static final void A01(FbUserSession fbUserSession, HP4 hp4, GIU giu, ThreadKey threadKey, ImmutableList immutableList, String str, ArrayList arrayList) {
        C35156GlW c35156GlW = new C35156GlW(hp4, 2);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        FLV flv = FLV.A03;
        HashSet hashSetA0e = AbstractC93764aE.A0e("evidenceType", hashSetA0x, hashSetA0x);
        ArrayList arrayListA15 = ECG.A15(arrayList);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put(AbstractC93724aA.A00(1572), immutableList);
        mapA0w.put(AbstractC93724aA.A00(1546), arrayListA15);
        String strA08 = new QQB().A00().A08(mapA0w);
        C24750yX.A0C(strA08);
        GDX gdx = new GDX(flv, null, null, strA08, hashSetA0e);
        AbstractC272018e.A05(164207);
        Context context = giu.A00;
        String str2 = giu.A02;
        new C34215GCx(context, fbUserSession, giu.A01, str2).A00(fbUserSession, c35156GlW, gdx, threadKey, str2, str);
    }
}
