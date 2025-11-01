package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.GqF */
/* loaded from: classes7.dex */
public final class C35333GqF implements HNY {
    public Context A00;
    public FbUserSession A01;
    public Boolean A02;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.HNY
    public ImmutableList Bkr(ImmutableList immutableList) {
        Number numberA0m;
        if (!immutableList.isEmpty() && this.A02.booleanValue()) {
            C272118f.A01(67762);
            FbUserSession fbUserSession = this.A01;
            AnonymousClass066.A00(fbUserSession);
            if (C18N.A1V(C1DO.A0A, C1CO.A0A(fbUserSession), 36321052377498782L)) {
                Number numberValueOf = Integer.valueOf(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
                Map mapA0w = AnonymousClass001.A0w();
                if (this.A00 != null) {
                    FbUserSession fbUserSession2 = this.A01;
                    AnonymousClass066.A00(fbUserSession2);
                    if (fbUserSession2 != null) {
                        FbUserSession fbUserSession3 = this.A01;
                        AnonymousClass066.A00(fbUserSession3);
                        mapA0w = ((C30237EEj) C1C7.A04(fbUserSession3, 99238)).A0R;
                        if (mapA0w != null && mapA0w.get("meta_ai_snippet") != null) {
                            numberValueOf = C18N.A0m("meta_ai_snippet", mapA0w);
                        }
                    }
                }
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                ImmutableList.Builder builder = ImmutableList.builder();
                for (int i = 0; i < immutableList.size(); i++) {
                    EEv eEv = (EEv) immutableList.get(i);
                    if (eEv != null) {
                        if (eEv.A01 == null || !eEv.A01._loggingName.equals("meta_ai_snippet")) {
                            builder.add((Object) eEv);
                        } else {
                            arrayListA0t.add(eEv);
                        }
                    }
                }
                ImmutableList immutableListBuild = builder.build();
                ImmutableList.Builder builder2 = ImmutableList.builder();
                boolean z = false;
                for (int i2 = 0; i2 < immutableListBuild.size(); i2++) {
                    EEv eEv2 = (EEv) immutableListBuild.get(i2);
                    if (eEv2 != null) {
                        if (eEv2.A01 != null && (numberA0m = C18N.A0m(eEv2.A01._loggingName, mapA0w)) != null && numberA0m.intValue() >= numberValueOf.intValue() && !z) {
                            builder2.addAll(arrayListA0t);
                            z = true;
                        }
                        if (eEv2.A01 == null || !eEv2.A01._loggingName.equals("meta_ai_typeahead")) {
                            builder2.add((Object) eEv2);
                        }
                    }
                }
                if (!z) {
                    builder2.addAll(arrayListA0t);
                }
                return builder2.build();
            }
        }
        return immutableList;
    }
}
