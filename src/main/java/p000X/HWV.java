package p000X;

import android.view.View;
import com.facebook.orca.R;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.video.plugins.common.VideoPlugin;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;

@Deprecated(message = "")
/* loaded from: classes8.dex */
public abstract class HWV implements InterfaceC162907ja {
    public C51056OjJ A00;
    public AbstractC39108Igg A01;
    public InterfaceC44137Krh A02;
    public C6IC A03;
    public VideoPlugin A04;
    public final RichVideoPlayer A05;
    public final C1CI A08;
    public final C1070450z A09;
    public final List A07 = new CopyOnWriteArrayList();
    public final List A06 = new CopyOnWriteArrayList();

    public HWV(C1CI c1ci, C1070450z c1070450z, RichVideoPlayer richVideoPlayer, C6IC c6ic) {
        this.A05 = richVideoPlayer;
        this.A03 = c6ic;
        this.A08 = c1ci;
        this.A09 = c1070450z;
    }

    public static final void A00(C51056OjJ c51056OjJ, RichVideoPlayer richVideoPlayer, C6J9 c6j9, AbstractC36482HUz abstractC36482HUz, boolean z) {
        C24750yX.A0G(abstractC36482HUz, 0);
        if (!z) {
            abstractC36482HUz.A0b(c6j9, richVideoPlayer, c51056OjJ);
        } else {
            if (c6j9 == null) {
                throw AnonymousClass001.A0O();
            }
            abstractC36482HUz.A0c(c6j9, richVideoPlayer, c51056OjJ);
        }
    }

    public static final void A01(HWV hwv, AbstractC36482HUz abstractC36482HUz) {
        boolean z = abstractC36482HUz instanceof VideoPlugin;
        if (z) {
            C1070450z c1070450z = hwv.A09;
            if ((c1070450z.A02 ? c1070450z.A00 : C18N.A1X(C1070450z.A00(c1070450z), 36311633500507693L)) && hwv.A05.A0G().A04 != null) {
                C18960nH.A0F("RichVideoPlayer", "VideoPlugin is available, should reuse it");
                return;
            }
        }
        if (abstractC36482HUz.A0C) {
            abstractC36482HUz.A0e(hwv.A03);
            return;
        }
        RichVideoPlayer richVideoPlayer = hwv.A05;
        abstractC36482HUz.A0S(richVideoPlayer);
        abstractC36482HUz.A0e(hwv.A03);
        List list = hwv.A07;
        if (z) {
            list.add(0, abstractC36482HUz);
        } else {
            list.add(abstractC36482HUz);
        }
        if ((abstractC36482HUz instanceof C7Lo) && hwv.A02 != null) {
            ((C7Lo) abstractC36482HUz).A0i(null);
        }
        if (z) {
            hwv.A04 = (VideoPlugin) abstractC36482HUz;
            ((HV0) richVideoPlayer).A03 = R.id._name_removed__res_0x7f0b182a;
            View viewFindViewById = richVideoPlayer.findViewById(R.id._name_removed__res_0x7f0b182a);
            ((HV0) richVideoPlayer).A06 = viewFindViewById;
            if (viewFindViewById == null) {
                throw AnonymousClass001.A0L(AbstractC93724aA.A00(740));
            }
        }
    }

    public final void A02(List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        List<AbstractC36482HUz> list2 = this.A07;
        for (AbstractC36482HUz abstractC36482HUz : list2) {
            if (list.contains(abstractC36482HUz.getClass())) {
                arrayListA0t.add(abstractC36482HUz);
            } else {
                if (abstractC36482HUz instanceof VideoPlugin) {
                    this.A04 = null;
                }
                abstractC36482HUz.A0Q();
                abstractC36482HUz.A0M();
                abstractC36482HUz.A0H();
                arrayListA0t2.add(abstractC36482HUz);
            }
        }
        list2.clear();
        this.A06.clear();
        list2.addAll(arrayListA0t);
    }

    @Override // p000X.InterfaceC162907ja
    public void Cqg(C6G2 c6g2) {
        C24750yX.A0G(c6g2, 0);
        C6IC c6ic = this.A03;
        String strValueOf = String.valueOf(c6ic != null ? C18O.A0Y(c6ic) : null);
        if (strValueOf == null) {
            strValueOf = "";
        }
        c6g2.A05("VideoPluginManager", "EventBus", strValueOf);
        Iterator it = this.A07.iterator();
        while (it.hasNext()) {
            ((AbstractC36482HUz) it.next()).Cqg(c6g2);
        }
    }
}
