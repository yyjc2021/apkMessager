package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.service.model.NewMessageResult;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Set;

/* renamed from: X.Gc3 */
/* loaded from: classes7.dex */
public final class C34592Gc3 implements C4H3, InterfaceC36352HPd {
    public static final Set A02 = C18N.A0y(AbstractC16250gj.A1E("chat:web", "web", "titan:web", "messenger:web"));
    public final FbSharedPreferences A00;
    public final String A01;

    public C34592Gc3() {
        FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
        ((C29561Jx) C272118f.A01(67657)).A00(this);
        this.A01 = (String) AbstractC93754aD.A0l(66270);
        this.A00 = fbSharedPreferencesA0W;
    }

    @Override // p000X.InterfaceC36352HPd
    public EnumC32462FLe AEk(FbUserSession fbUserSession, NewMessageResult newMessageResult) {
        C48c c48cEdit;
        C24750yX.A0G(newMessageResult, 1);
        Message message = newMessageResult.A01;
        long j = message.A05;
        if (GHV.A00(message, this.A01)) {
            ImmutableMap immutableMap = message.A1B;
            if (immutableMap != null && immutableMap.containsKey(Property.SYMBOL_Z_ORDER_SOURCE) && A02.contains(immutableMap.get(Property.SYMBOL_Z_ORDER_SOURCE))) {
                c48cEdit = this.A00.edit();
                c48cEdit.CkB(GHV.A03, j);
            } else {
                c48cEdit = this.A00.edit();
                c48cEdit.Co4(GHV.A03);
            }
            c48cEdit.commit();
        } else {
            long jAxM = this.A00.AxM(GHV.A03, -1L);
            if (j <= jAxM || j - jAxM > 180000) {
                return EnumC32462FLe.A02;
            }
        }
        return EnumC32462FLe.A07;
    }

    @Override // p000X.C4H3
    public void AG0() {
        C48c c48cEdit = this.A00.edit();
        c48cEdit.Co4(GHV.A03);
        c48cEdit.commit();
    }

    @Override // p000X.InterfaceC36352HPd
    public String name() {
        return "LastWebSentRule";
    }
}
