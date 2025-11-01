package p000X;

import com.facebook.presence.note.presentation.models.NoteUserProfileStyle$NoteUserProfileStyleSerialized$Companion;
import java.util.List;
import kotlinx.serialization.Serializable;
import redex.C$StoreFenceHelper;

@Serializable
/* renamed from: X.EsF */
/* loaded from: classes7.dex */
public final class C31765EsF extends C0JW {
    public List A00 = null;
    public static final NoteUserProfileStyle$NoteUserProfileStyleSerialized$Companion Companion = new NoteUserProfileStyle$NoteUserProfileStyleSerialized$Companion();
    public static final C47R[] A01 = {new C2WP(C5IV.A01)};

    public C31765EsF() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C31765EsF) && C24750yX.areEqual(this.A00, ((C31765EsF) obj).A00));
    }

    public int hashCode() {
        List list = this.A00;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }
}
