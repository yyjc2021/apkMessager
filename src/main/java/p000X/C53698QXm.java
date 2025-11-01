package p000X;

import android.util.Pair;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.json.JSONObject;

/* renamed from: X.QXm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53698QXm {
    public static final File A00(InterfaceC55875RrU interfaceC55875RrU, String str) throws IOException {
        File fileALy = interfaceC55875RrU.ALy("media_composition_and_media_metadata_spec_wf", ".json", str);
        if (fileALy != null) {
            return fileALy;
        }
        throw AnonymousClass001.A0H("Failed to create spec file");
    }

    public final Pair A01(InterfaceC55875RrU interfaceC55875RrU, String str) throws Exception {
        C24750yX.A0G(interfaceC55875RrU, 1);
        File fileA00 = null;
        try {
            if (!AnonymousClass001.A0F(interfaceC55875RrU.ApE(), AbstractC10760Rg.A0k("media_composition_and_media_metadata_spec_wf", str, ".json")).exists()) {
                throw new FileNotFoundException("Spec file is not found");
            }
            fileA00 = A00(interfaceC55875RrU, str);
            if (fileA00.length() == 0) {
                throw AbstractC50864Ofz.A12("Spec file found for ", str, " but is empty");
            }
            JSONObject jSONObjectA18 = C18N.A18(C0KJ.A00(fileA00, AnonymousClass062.A05));
            try {
                try {
                    C54044Qmv c54044QmvA00 = C54044Qmv.A00(new Q8L(), jSONObjectA18.getJSONObject("mediaComposition"));
                    try {
                        try {
                            C53733QZw c53733QZwA01 = C53733QZw.A0N.A01(jSONObjectA18.getJSONObject("mediaMetadata"));
                            fileA00.getCanonicalPath();
                            return AbstractC36435HSq.A0e(c54044QmvA00, c53733QZwA01);
                        } catch (Exception e) {
                            throw new IOException(AbstractC10760Rg.A0x("Failed to deserialize MediaMetadata object from JSON for session: ", str, ", path: ", fileA00.getCanonicalPath()), e);
                        }
                    } catch (Exception e2) {
                        throw new IOException(AbstractC10760Rg.A0x("Failed to retrieve MediaMetadata JSON from spec file for session: ", str, ", path: ", fileA00.getCanonicalPath()), e2);
                    }
                } catch (Exception e3) {
                    throw new IOException(AbstractC10760Rg.A0x("Failed to deserialize MediaComposition object from JSON for session: ", str, ", path: ", fileA00.getCanonicalPath()), e3);
                }
            } catch (Exception e4) {
                throw new IOException(AbstractC10760Rg.A0x("Failed to retrieve MediaComposition JSON from spec file for session: ", str, ", path: ", fileA00.getCanonicalPath()), e4);
            }
        } catch (Exception e5) {
            if (fileA00 == null) {
                throw C18N.A0r(AbstractC10760Rg.A0Z("Spec file is not found for session ID: ", str), e5);
            }
            fileA00.getCanonicalPath();
            throw e5;
        }
    }
}
