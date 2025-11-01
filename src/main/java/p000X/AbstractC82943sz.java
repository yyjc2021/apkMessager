package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.animatedemoji.NotesAnimatedEmoji;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* renamed from: X.3sz */
/* loaded from: classes3.dex */
public abstract class AbstractC82943sz {
    public static final ArrayList A00(FbUserSession fbUserSession, NoteTypeEnum noteTypeEnum, Capabilities capabilities, String str, boolean z) {
        Collection collectionA1H;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(capabilities, 4);
        if (noteTypeEnum == null) {
            return null;
        }
        int iOrdinal = noteTypeEnum.ordinal();
        if (iOrdinal != 0) {
            String str2 = "music";
            if (iOrdinal == 1) {
                collectionA1H = AbstractC16250gj.A1H("music", "text");
            } else if (iOrdinal == 2) {
                Collection collectionSingletonList = Collections.singletonList(str2);
                C24750yX.A0C(collectionSingletonList);
                collectionA1H = collectionSingletonList;
            } else {
                if (iOrdinal == 4) {
                    str2 = "gif";
                } else if (iOrdinal != 5) {
                    collectionA1H = C17700kr.A00;
                } else {
                    str2 = "moods";
                }
                Collection collectionSingletonList2 = Collections.singletonList(str2);
                C24750yX.A0C(collectionSingletonList2);
                collectionA1H = collectionSingletonList2;
            }
        } else {
            NotesAnimatedEmoji notesAnimatedEmoji = (NotesAnimatedEmoji) C272118f.A01(68417);
            if (str == null) {
                str = "";
            }
            ArrayList arrayListA1E = AbstractC16250gj.A1E("text");
            collectionA1H = arrayListA1E;
            if (notesAnimatedEmoji.A03(str)) {
                arrayListA1E.add(notesAnimatedEmoji.A02(fbUserSession, str) ? "gif_animated_emoji" : "standard_animated_emoji");
                collectionA1H = arrayListA1E;
            }
        }
        ArrayList arrayListA0g = AbstractC12100Xa.A0g(collectionA1H);
        if (z) {
            arrayListA0g.add("mention");
        }
        if (capabilities.A00(2)) {
            arrayListA0g.add("simple_reshare");
        }
        if (capabilities.A00(3)) {
            arrayListA0g.add("edited_simple_reshare");
        }
        if (capabilities.A00(4)) {
            arrayListA0g.add("simple_draft");
        }
        if (!capabilities.A00(5)) {
            return arrayListA0g;
        }
        arrayListA0g.add("edited_draft");
        return arrayListA0g;
    }
}
