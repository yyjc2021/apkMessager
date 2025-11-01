package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.rowselector.event.ExpressionClickedEvent;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.DYs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28381DYs implements InterfaceC164527mK {
    public FbUserSession A00;
    public InterfaceC161447h8 A01;
    public HashSet A02;
    public boolean A03;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A02;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0t = AbstractC22361AkM.A0t(ExpressionClickedEvent.class);
        this.A02 = hashSetA0t;
        return hashSetA0t;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "CombinedExpressionPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        String strA00;
        if (composerEvent instanceof ExpressionClickedEvent) {
            if (!this.A03) {
                this.A03 = true;
            }
            ExpressionClickedEvent expressionClickedEvent = (ExpressionClickedEvent) composerEvent;
            InterfaceC161447h8 interfaceC161447h8 = this.A01;
            FbUserSession fbUserSession = this.A00;
            int iA04 = AbstractC93754aD.A04(expressionClickedEvent, interfaceC161447h8, 1);
            C24750yX.A0G(fbUserSession, 3);
            A25 a25 = (A25) C1C7.A05(fbUserSession, 69442);
            int iIntValue = expressionClickedEvent.A00.intValue();
            if (iIntValue == 0) {
                strA00 = "SUGGESTED";
            } else if (iIntValue == 1) {
                strA00 = C18M.A00(303);
            } else if (iIntValue == iA04) {
                strA00 = "GIFS";
            } else {
                if (iIntValue != 3) {
                    throw C18N.A16();
                }
                strA00 = "EMOJI";
            }
            a25.A00(interfaceC161447h8, strA00);
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A03) {
            return;
        }
        this.A03 = true;
    }
}
