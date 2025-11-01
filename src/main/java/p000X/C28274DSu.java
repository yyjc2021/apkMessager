package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.customthreads.threadsettings.picker.ThreadCustomizationPickerFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* renamed from: X.DSu */
/* loaded from: classes6.dex */
public final class C28274DSu implements MailboxCallback {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C27117Cp9 A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ C3IN A03;

    public C28274DSu(FbUserSession fbUserSession, C27117Cp9 c27117Cp9, ThreadKey threadKey, C3IN c3in) {
        this.A01 = c27117Cp9;
        this.A03 = c3in;
        this.A02 = threadKey;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0065  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        LithoView lithoView;
        C1GB c1gbA06;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
        C32279F9e c32279F9e = (C32279F9e) ((MailboxNullable) obj).value;
        if (c32279F9e != null) {
            C3IN c3in = this.A03;
            ThreadKey threadKey = this.A02;
            Iterator it = AbstractC22359AkK.A14(c32279F9e).iterator();
            while (it.hasNext()) {
                int iA03 = AbstractC22352AkD.A03(it);
                if (!c32279F9e.mResultSet.getBoolean(iA03, 3)) {
                    if (AbstractC22357AkI.A01(c32279F9e, iA03) != 7) {
                        builderA0x.add((Object) C3IN.A00(c3in, c32279F9e, iA03));
                    } else if (C18N.A1X(C131156Fa.A00((C131156Fa) C273418w.A0D(c3in.A02)), 36323045228629801L) && threadKey != null) {
                        Long nullableLong = c32279F9e.mResultSet.getNullableLong(iA03, 81);
                        long jA0w = threadKey.A0w();
                        if (nullableLong != null && nullableLong.longValue() == jA0w) {
                        }
                    }
                }
                if (c32279F9e.mResultSet.getInteger(iA03, 8) == 2) {
                    builderA0x2.add((Object) C3IN.A00(c3in, c32279F9e, iA03));
                }
            }
        }
        C27117Cp9 c27117Cp9 = this.A01;
        C3IN c3in2 = this.A03;
        ImmutableList immutableListA01 = C1C4.A01(builderA0x);
        ImmutableList immutableListA012 = C1C4.A01(builderA0x2);
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(immutableListA01));
        Iterator<E> it2 = immutableListA01.iterator();
        while (it2.hasNext()) {
            ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) it2.next();
            Long lValueOf = Long.valueOf(threadThemeInfo.A0S);
            C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
            c33291beA0Z.A01 = threadThemeInfo;
            c33291beA0Z.A00 = threadThemeInfo;
            linkedHashMapA0s.put(lValueOf, c33291beA0Z);
        }
        ArrayList<ThreadThemeInfo> arrayListA0t = AnonymousClass001.A0t();
        Iterator<E> it3 = immutableListA012.iterator();
        while (it3.hasNext()) {
            Object next = it3.next();
            if (linkedHashMapA0s.containsKey(Long.valueOf(((ThreadThemeInfo) next).A0S))) {
                arrayListA0t.add(next);
            }
        }
        for (ThreadThemeInfo threadThemeInfo2 : arrayListA0t) {
            C33291be c33291be = (C33291be) linkedHashMapA0s.get(Long.valueOf(threadThemeInfo2.A0S));
            if (c33291be != null) {
                c33291be.A00 = threadThemeInfo2;
            }
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA0s);
        while (itA10.hasNext()) {
            builder.add(AbstractC165627oS.A0o(c3in2.A01).CsK(((C33291be) AnonymousClass001.A13(itA10).getValue()).A00()));
        }
        ImmutableList immutableListA013 = C1C4.A01(builder);
        if (!immutableListA013.isEmpty()) {
            ThreadCustomizationPickerFragment threadCustomizationPickerFragment = c27117Cp9.A01;
            lithoView = threadCustomizationPickerFragment.A03;
            if (lithoView != null) {
                C41681s6 c41681s6 = c27117Cp9.A00;
                CJO cjo = CJO.A02;
                MigColorScheme migColorScheme = threadCustomizationPickerFragment.A0A;
                if (migColorScheme != null) {
                    c1gbA06 = ThreadCustomizationPickerFragment.A06(c41681s6, threadCustomizationPickerFragment, cjo, migColorScheme, immutableListA013);
                    lithoView.A10(c1gbA06);
                    return;
                }
                AbstractC22352AkD.A15();
                throw C0RU.createAndThrow();
            }
            return;
        }
        C18960nH.A0F("ThreadCustomizationPickerFragment", "Failed to fetch thread themes. Result is empty");
        ThreadCustomizationPickerFragment threadCustomizationPickerFragment2 = c27117Cp9.A01;
        C41681s6 c41681s62 = c27117Cp9.A00;
        lithoView = threadCustomizationPickerFragment2.A03;
        if (lithoView != null) {
            CJO cjo2 = CJO.A03;
            ImmutableList immutableListA0c = C18N.A0c();
            MigColorScheme migColorScheme2 = threadCustomizationPickerFragment2.A0A;
            if (migColorScheme2 != null) {
                c1gbA06 = ThreadCustomizationPickerFragment.A06(c41681s62, threadCustomizationPickerFragment2, cjo2, migColorScheme2, immutableListA0c);
                lithoView.A10(c1gbA06);
                return;
            }
            AbstractC22352AkD.A15();
            throw C0RU.createAndThrow();
        }
    }
}
