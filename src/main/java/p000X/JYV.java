package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.montage.model.art.ArtPickerCategory;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes8.dex */
public final class JYV {
    public final /* synthetic */ C42349K4c A00;

    public JYV(C42349K4c c42349K4c) {
        this.A00 = c42349K4c;
    }

    public void A00(ArtItem artItem, ArtPickerCategory artPickerCategory, Map map) {
        C42349K4c c42349K4c = this.A00;
        CallerContext callerContext = C42349K4c.A1j;
        JT9 jt9 = c42349K4c.A1M;
        FDL fdl = new FDL(0, map, artPickerCategory, artItem, jt9);
        jt9.locationSettingsOptInCore.A01(jt9.A02, fdl, "location_frame_click_handler", MJh.A0Z, JT9.A03);
    }

    public void A01(EnumC39851Ivw enumC39851Ivw) {
        C42349K4c c42349K4c = this.A00;
        c42349K4c.A0T();
        MontageComposerFragment montageComposerFragment = c42349K4c.A1D;
        ThreadKey threadKey = montageComposerFragment.A0B.A05;
        int iOrdinal = enumC39851Ivw.ordinal();
        Integer num = iOrdinal != 2 ? iOrdinal != 17 ? iOrdinal != 4 ? C0RG.A00 : C0RG.A02 : C0RG.A1G : C0RG.A1O;
        if (threadKey == null || num == C0RG.A00 || !C6HW.A04(montageComposerFragment.A0A)) {
            return;
        }
        ((C131586Hi) c42349K4c.A0G.get()).A02(threadKey.A06, num, C0RG.A0N, JEY.A00(montageComposerFragment.A0A), c42349K4c.A1b);
    }

    public void A02(MusicData musicData, long j, long j2) {
        C42349K4c c42349K4c = this.A00;
        CallerContext callerContext = C42349K4c.A1j;
        KDA kda = c42349K4c.A1L;
        kda.A0X = musicData;
        kda.A01 = j;
        kda.A00 = j2;
        Iterator it = kda.A0Q.A0W.iterator();
        while (it.hasNext()) {
            ((InterfaceC44291KuC) it.next()).CGP(musicData);
        }
        if (musicData != null || c42349K4c.A1Y == null) {
            return;
        }
        CanvasEditorView canvasEditorView = c42349K4c.A1J;
        if (canvasEditorView.A0W() != null) {
            canvasEditorView.A0W().DGs(c42349K4c.A1Y);
            c42349K4c.A1Y = null;
        }
    }
}
