package p000X;

import android.text.SpannableString;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.model.note.NoteMetadata;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.7MD, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7MD extends AbstractC187958sr {
    @Override // p000X.AbstractC187958sr
    public C130956Dz A03(Capabilities capabilities, AbstractC187088rA abstractC187088rA, String str) throws NoSuchMethodException, SecurityException {
        NoteMetadata noteMetadata;
        C190878yk c190878yk;
        C24750yX.A0I(abstractC187088rA, str);
        boolean z = false;
        if (abstractC187088rA instanceof C5W2) {
            NoteMetadata noteMetadata2 = (NoteMetadata) abstractC187088rA.B09(C5WQ.A00);
            if (((noteMetadata2 == null || (c190878yk = noteMetadata2.A00) == null) ? null : c190878yk.A0D()) == EnumC170697y2.MENTION) {
                z = true;
            }
        }
        if (z && (noteMetadata = (NoteMetadata) abstractC187088rA.B09(C5WQ.A00)) != null) {
            ImmutableList immutableListA07 = noteMetadata.A00.A07("mentions", C153407Ff.class);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator<E> it = immutableListA07.iterator();
            while (it.hasNext()) {
                arrayListA0t.add(new C153397Fe(AbstractC93744aC.A11(it)));
            }
            if (!arrayListA0t.isEmpty()) {
                C81603qZ c81603qZ = (C81603qZ) C272118f.A01(100429);
                SpannableString spannableStringValueOf = SpannableString.valueOf(str);
                c81603qZ.A05(spannableStringValueOf, C1BN.A02(), arrayListA0t);
                if (spannableStringValueOf != null) {
                    return new C130956Dz(spannableStringValueOf);
                }
                C2N6.A07(spannableStringValueOf, "text");
                throw C0RU.createAndThrow();
            }
        }
        return null;
    }
}
