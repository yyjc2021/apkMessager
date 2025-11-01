package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.messaging.reactions.FastMessageReactionsPanelView;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Map;

/* renamed from: X.8sv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187998sv implements InterfaceC22277Aix {

    /* renamed from: $t */
    public final int f548$t;
    public final Object A00;

    @NeverInline
    public C187998sv(Object obj, int i) {
        this.f548$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC22277Aix
    public final void CO1(List list) {
        boolean z;
        Map map;
        switch (this.f548$t) {
            case 0:
                FastMessageReactionsPanelView fastMessageReactionsPanelView = (FastMessageReactionsPanelView) this.A00;
                for (int i = 0; i < list.size(); i++) {
                    C9Uo c9Uo = fastMessageReactionsPanelView.A0k[i];
                    String str = ((Reaction) list.get(i)).A01;
                    C200509el c200509el = fastMessageReactionsPanelView.A0V;
                    boolean zA0Q = C24750yX.A0Q(0, str, c200509el);
                    c9Uo.A0D = str;
                    Drawable drawableB8a = c9Uo.A0C.B8a(c9Uo.A05, new Reaction(str, C0RG.A00));
                    if (drawableB8a != null) {
                        drawableB8a.setCallback(c9Uo.A07);
                        int i2 = c9Uo.A02;
                        drawableB8a.setBounds(0, 0, i2, i2);
                    } else {
                        drawableB8a = null;
                    }
                    c9Uo.A06 = drawableB8a;
                    synchronized (c200509el) {
                        z = c200509el.A04;
                    }
                    if (z) {
                        synchronized (c200509el) {
                            map = c200509el.A03;
                        }
                        C55J c55j = map != null ? (C55J) map.get(str) : null;
                        c9Uo.A09 = null;
                        c9Uo.A00(c55j);
                    }
                    fastMessageReactionsPanelView.A0k[i].A0E = zA0Q;
                }
                fastMessageReactionsPanelView.invalidate();
                return;
            case 1:
                C209159wu c209159wu = (C209159wu) this.A00;
                ImmutableSet immutableSet = C6UQ.A0V;
                c209159wu.A00(((Reaction) C18N.A0p(list)).A01);
                return;
            default:
                C24750yX.A0G(list, 0);
                ((C03G) this.A00).element = AbstractC12100Xa.A0m(list);
                return;
        }
    }
}
