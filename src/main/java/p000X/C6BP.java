package p000X;

import android.net.Uri;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.model.xma.citations.AISearchSource;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.6BP, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6BP implements InterfaceC163217k5 {
    public static final C03L A00 = new C03L("\\[[^\\]]*\\]");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0101  */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.InterfaceC163217k5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC164647mX CjJ(C6BA c6ba, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) throws UnsupportedEncodingException {
        Object next;
        ?? A0t;
        C130906Du c130906Du;
        Object objDecode;
        String string;
        C130906Du c130906Du2;
        String str;
        C24750yX.A0G(interfaceC164647mX, 0);
        C186338pp c186338pp = (C186338pp) interfaceC164647mX.B09(C130106Aj.A00);
        if ((interfaceC164647mX instanceof C113955Wf) && c186338pp != null) {
            Iterator it = ((List) c186338pp.A00).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                InterfaceC1519178w interfaceC1519178w = (InterfaceC1519178w) ((C186418px) next).A00;
                String strA0r = null;
                if ((interfaceC1519178w instanceof C130906Du) && (c130906Du2 = (C130906Du) interfaceC1519178w) != null && (str = c130906Du2.A06) != null) {
                    strA0r = AbstractC93744aC.A0r(str);
                }
                if (AbstractC18140lj.A0c(strA0r, C6FS.A0E.actionName, true) || AbstractC18140lj.A0c(strA0r, C6FS.A0F.actionName, true)) {
                    break;
                }
            }
            C186418px c186418px = (C186418px) next;
            InterfaceC1519178w interfaceC1519178w2 = c186418px != null ? (InterfaceC1519178w) c186418px.A00 : null;
            if (!(interfaceC1519178w2 instanceof C130906Du) || (c130906Du = (C130906Du) interfaceC1519178w2) == null || (objDecode = c130906Du.A01) == null) {
                A0t = C17700kr.A00;
                if (!A0t.isEmpty()) {
                    return ((AbstractC187088rA) interfaceC164647mX).A6k(C142736lx.A00, new C186288pk((List) A0t, 4));
                }
            } else {
                try {
                    objDecode = URLDecoder.decode(objDecode.toString(), "UTF-8");
                    string = objDecode;
                } catch (IllegalArgumentException unused) {
                    string = objDecode.toString();
                }
                C24750yX.A0F(string);
                Uri uri = Uri.parse(A00.A03(string, C160977gN.A00));
                C24750yX.A0C(uri);
                List<String> queryParameters = uri.getQueryParameters("source_titles");
                List<String> queryParameters2 = uri.getQueryParameters("source_sub_titles");
                List<String> queryParameters3 = uri.getQueryParameters("source_urls");
                List<String> queryParameters4 = uri.getQueryParameters("copy_link_urls");
                if (queryParameters.size() == queryParameters2.size() && queryParameters2.size() == queryParameters3.size()) {
                    boolean zA1P = AnonymousClass001.A1P(queryParameters4.size(), queryParameters3.size());
                    A0t = AnonymousClass001.A0t();
                    int size = queryParameters.size();
                    for (int i = 0; i < size; i++) {
                        A0t.add(new AISearchSource((String) AbstractC93744aC.A0g(queryParameters, i), queryParameters2.get(i), (String) AbstractC93744aC.A0g(queryParameters3, i), zA1P ? C18N.A0w(queryParameters4, i) : null, null));
                    }
                }
                if (!A0t.isEmpty()) {
                }
            }
        }
        return interfaceC164647mX;
    }
}
