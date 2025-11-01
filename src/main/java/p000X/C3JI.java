package p000X;

import android.os.Parcelable;
import com.facebook.messaging.tray.model.metadata.notes.TrayListItemNotePromptsMetadata;
import com.facebook.messaging.tray.plugins.loader.noteprompts.TrayNotePromptsLoaderImpl;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.3JI, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3JI {
    public final /* synthetic */ C35881gm A00;
    public final /* synthetic */ TrayNotePromptsLoaderImpl A01;

    @NeverInline
    public C3JI(C35881gm c35881gm, TrayNotePromptsLoaderImpl trayNotePromptsLoaderImpl) {
        this.A01 = trayNotePromptsLoaderImpl;
        this.A00 = c35881gm;
    }

    public void A00(ImmutableList immutableList) {
        TrayNotePromptsLoaderImpl trayNotePromptsLoaderImpl = this.A01;
        C56682gM c56682gM = (C56682gM) C273418w.A0D(trayNotePromptsLoaderImpl.A03);
        synchronized (c56682gM) {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                C56682gM.A02(null, null, c56682gM, (NotePrompt) it.next(), null, null, null);
            }
        }
        trayNotePromptsLoaderImpl.A00 = immutableList;
        C35881gm c35881gm = this.A00;
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
        Iterator<E> it2 = immutableList.iterator();
        while (it2.hasNext()) {
            NotePrompt notePrompt = (NotePrompt) it2.next();
            C56452fc c56452fc = new C56452fc();
            c56452fc.A00(notePrompt.A06);
            Parcelable.Creator creator = HeterogeneousMap.CREATOR;
            C35821gg c35821ggA00 = C35811gf.A00();
            AnonymousClass289 anonymousClass289 = TrayListItemNotePromptsMetadata.A01;
            TrayListItemNotePromptsMetadata trayListItemNotePromptsMetadata = new TrayListItemNotePromptsMetadata();
            trayListItemNotePromptsMetadata.A00 = notePrompt;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c35821ggA00.A01(anonymousClass289, trayListItemNotePromptsMetadata);
            c56452fc.A01(c35821ggA00.A00());
            arrayListA1R.add(new C56462fd(c56452fc));
        }
        c35881gm.A00(arrayListA1R, "NOTEPROMPTS");
    }
}
