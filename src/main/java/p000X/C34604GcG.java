package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.GcG */
/* loaded from: classes7.dex */
public final class C34604GcG implements OXZ {
    @Override // p000X.OXZ
    public Map getExtraFileFromWorkerThread(File file, FbUserSession fbUserSession) throws IOException {
        ImmutableMap immutableMapBuild;
        C24750yX.A0I(file, fbUserSession);
        EM9 em9 = (EM9) C1C7.A05(fbUserSession, 100458);
        synchronized (em9) {
            if (em9.A02()) {
                ImmutableMap.Builder builderA15 = ECF.A15();
                Iterator itA12 = AnonymousClass001.A12(em9.A05);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    builderA15.put(AnonymousClass001.A0j(entryA13), ImmutableList.copyOf((Collection) entryA13.getValue()));
                }
                immutableMapBuild = builderA15.build();
            } else {
                immutableMapBuild = RegularImmutableMap.A03;
            }
            C24750yX.A0C(immutableMapBuild);
        }
        C06A c06aA0E = ECF.A0E(immutableMapBuild.size());
        Iterator itA15 = ECH.A15(immutableMapBuild);
        while (itA15.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(itA15);
            String strA0j = AnonymousClass001.A0j(entryA132);
            ImmutableCollection immutableCollection = (ImmutableCollection) entryA132.getValue();
            if (strA0j == null) {
                throw AnonymousClass001.A0O();
            }
            int length = strA0j.length();
            StringBuilder sb = new StringBuilder(length);
            for (int i = 0; i < length; i++) {
                int iCodePointAt = strA0j.codePointAt(i);
                sb.append(Character.isLetterOrDigit(iCodePointAt) ? Integer.valueOf(iCodePointAt) : '_');
            }
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("list_creator_debugger-%s.txt", C24750yX.A03(sb));
            File file2 = new File(file, strLocaleSafe);
            PrintWriter printWriter = new PrintWriter(file2);
            try {
                printWriter.write(AbstractC10760Rg.A0a("Surface: ", strA0j, '\n'));
                if (immutableCollection != null) {
                    C4GG c4ggA0e = C18N.A0e(immutableCollection);
                    while (c4ggA0e.hasNext()) {
                        printWriter.write(AbstractC10760Rg.A0M(AnonymousClass001.A0h(c4ggA0e), '\n'));
                    }
                }
                printWriter.close();
                c06aA0E.put(strLocaleSafe, Uri.fromFile(file2).toString());
            } finally {
            }
        }
        return c06aA0E;
    }

    @Override // p000X.OXZ
    public String getName() {
        return "MessagingList";
    }

    @Override // p000X.OXZ
    public boolean shouldSendAsync() {
        return false;
    }
}
