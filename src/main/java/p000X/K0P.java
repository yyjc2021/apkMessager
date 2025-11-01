package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.contentsearch.ContentSearchResultItemView;
import com.facebook.p116ui.media.contentsearch.ContentSearchResultsView;
import com.facebook.stickers.model.Sticker;
import com.google.common.base.Preconditions;
import java.util.EnumMap;

/* loaded from: classes8.dex */
public final class K0P implements View.OnLongClickListener {

    /* renamed from: $t */
    public final int f2322$t;
    public final Object A00;
    public final Object A01;

    public K0P(Object obj, Object obj2, int i) {
        this.f2322$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        C42018Jtu c42018Jtu;
        InterfaceC44601KzL interfaceC44601KzL;
        InterfaceC44601KzL interfaceC44601KzL2;
        switch (this.f2322$t) {
            case 0:
                return false;
            case 1:
                Emoji emoji = ((AbstractC37596HtV) this.A01).A00;
                C37518HsD c37518HsD = (C37518HsD) this.A00;
                if (((InterfaceC77103i2) c37518HsD.A04.get()).BRp(emoji)) {
                    C37518HsD.A00(view, c37518HsD.A02, c37518HsD, emoji);
                    return true;
                }
                C27568Cxm c27568Cxm = c37518HsD.A08;
                if (c27568Cxm == null) {
                    return true;
                }
                c27568Cxm.A01(emoji);
                return true;
            case 2:
                C27568Cxm c27568Cxm2 = ((C37518HsD) this.A00).A08;
                if (c27568Cxm2 == null) {
                    return false;
                }
                c27568Cxm2.A01((Emoji) this.A01);
                return true;
            default:
                ContentSearchResultItemView contentSearchResultItemView = (ContentSearchResultItemView) this.A00;
                if (contentSearchResultItemView.A04 == null) {
                    return false;
                }
                Preconditions.checkNotNull(view);
                C40735JQe c40735JQe = contentSearchResultItemView.A04;
                C37529HsO c37529HsO = c40735JQe.A01;
                CallerContext callerContext = C37529HsO.A0a;
                if (c37529HsO.A09 == null) {
                    return false;
                }
                Object tag = view.getTag();
                if (tag instanceof MediaResource) {
                    MediaResource mediaResource = (MediaResource) tag;
                    C46R c46r = (C46R) view.getLayoutParams();
                    if (c46r == null) {
                        return false;
                    }
                    c46r.A00.A03();
                    ContentSearchResultsView contentSearchResultsView = c37529HsO.A09.A00;
                    C41595JkB c41595JkB = contentSearchResultsView.A05;
                    if (c41595JkB == null) {
                        return false;
                    }
                    C41595JkB.A00(mediaResource, c41595JkB);
                    contentSearchResultsView.A0C = true;
                    return true;
                }
                if (!(tag instanceof Sticker)) {
                    return false;
                }
                Sticker sticker = (Sticker) tag;
                if (!C5x9.A01(sticker)) {
                    c37529HsO.A0L.get();
                }
                C46R c46r2 = (C46R) view.getLayoutParams();
                EnumMap enumMap = new EnumMap(EnumC146436sZ.class);
                enumMap.put((EnumMap) EnumC146436sZ.A0A, (EnumC146436sZ) new KI6(0, c46r2, sticker, c40735JQe));
                HTL htl = (HTL) c37529HsO.A0K.get();
                Context context = c37529HsO.A0G;
                FbUserSession fbUserSession = c40735JQe.A00;
                C40684JOb c40684JOb = c37529HsO.A09.A00.A06;
                htl.A1M(context, fbUserSession, null, null, ((c40684JOb == null || (interfaceC44601KzL2 = ((C42018Jtu) c40684JOb.A00.A00).A0A) == null) ? null : interfaceC44601KzL2.Ai0()).A15()).A03(context, view, null, c37529HsO.A04, sticker, c37529HsO.A0C, CKJ.A06, enumMap, new C43227KbE(2));
                if (EnumC39979Iy0.LOCKED == sticker.A09 || c46r2 == null) {
                    return false;
                }
                int iA03 = c46r2.A00.A03();
                JOZ joz = c37529HsO.A09.A00.A03;
                if (joz == null || (interfaceC44601KzL = (c42018Jtu = (C42018Jtu) joz.A00.A00).A0A) == null) {
                    return false;
                }
                interfaceC44601KzL.CWg(sticker, c42018Jtu.A0D, c42018Jtu.A0K, iA03);
                return false;
        }
    }
}
