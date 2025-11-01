package com.facebook.presence.note.settings.util;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.List;
import p000X.AbstractC272018e;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C114305Yu;
import p000X.C114325Yw;
import p000X.C18N;
import p000X.C18O;
import p000X.C1C4;
import p000X.C1CO;
import p000X.C22559Ane;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C28999Dkp;
import p000X.C2C1;
import p000X.C4GG;
import p000X.C5L7;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class NotesCustomAudienceParser {
    /* JADX WARN: Code restructure failed: missing block: B:100:0x009d, code lost:
    
        r6 = 2132021236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x00e8, code lost:
    
        if (r4 != 3) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x009b, code lost:
    
        if (r4 == 3) goto L100;
     */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(Context context, FbUserSession fbUserSession, ImmutableList immutableList, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C28999Dkp c28999Dkp;
        String string;
        int i;
        int i2;
        Object[] objArrA1a;
        Object objValueOf;
        if (C28999Dkp.A00(4, interfaceC09350Kg)) {
            c28999Dkp = (C28999Dkp) interfaceC09350Kg;
            int i3 = c28999Dkp.A00;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c28999Dkp.A00 = i3 - Integer.MIN_VALUE;
            } else {
                c28999Dkp = new C28999Dkp(this, interfaceC09350Kg, 4);
            }
        }
        Object objA00 = c28999Dkp.A04;
        C0AY c0ay = C0AY.A02;
        int i4 = c28999Dkp.A00;
        if (i4 == 0) {
            C0AX.A01(objA00);
            C114325Yw c114325YwA00 = ((C114305Yu) C273318u.A05(context, 66827)).A00(immutableList);
            c28999Dkp.A01 = this;
            c28999Dkp.A02 = fbUserSession;
            c28999Dkp.A03 = context;
            c28999Dkp.A05 = z;
            c28999Dkp.A00 = 1;
            objA00 = C5L7.A00(c114325YwA00.A00(), c28999Dkp);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i4 != 1) {
                throw AnonymousClass001.A0N();
            }
            z = c28999Dkp.A05;
            context = (Context) c28999Dkp.A03;
            fbUserSession = (FbUserSession) c28999Dkp.A02;
            C0AX.A01(objA00);
        }
        ImmutableList immutableList2 = ((C2C1) objA00).A02;
        if (immutableList2.isEmpty()) {
            return null;
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableList2);
        while (c4ggA0e.hasNext()) {
            String str = C18N.A0Z(c4ggA0e).A0a.firstName;
            if (str != null) {
                builderA0x.add((Object) str);
            }
        }
        List listA00 = C22559Ane.A00(C1C4.A01(builderA0x), 15);
        int size = immutableList2.size();
        int size2 = listA00.size();
        if (size2 == 0) {
            string = context.getString(z ? 2132029302 : 2132029301);
        } else if (size2 != 1) {
            if (size2 != 2) {
                if (size2 == 3) {
                }
                i2 = 2132021238;
                objArrA1a = C18O.A1a(listA00.get(0), listA00.get(1), size - 2);
            } else if (size == 2) {
                i2 = 2132021234;
                objArrA1a = new Object[2];
                objArrA1a[0] = listA00.get(0);
                objValueOf = listA00.get(1);
                objArrA1a[1] = objValueOf;
            }
            string = context.getString(i2, objArrA1a);
        } else {
            if (size != 1) {
                i2 = 2132021235;
                if (size != 2) {
                    i2 = 2132021237;
                    objArrA1a = new Object[2];
                    objArrA1a[0] = listA00.get(0);
                    objValueOf = Integer.valueOf(size - 1);
                    objArrA1a[1] = objValueOf;
                    string = context.getString(i2, objArrA1a);
                }
            } else {
                i2 = 2132021233;
            }
            objArrA1a = new Object[]{listA00.get(0)};
            string = context.getString(i2, objArrA1a);
        }
        C24750yX.A0C(string);
        AbstractC272018e.A05(68418);
        boolean zA1X = C18N.A1X(C1CO.A0A(fbUserSession), 36320077410680829L);
        if (size2 == 1 && size == 1) {
            i = 2132029306;
            if (zA1X) {
                i = 2132029305;
            }
        } else {
            i = 2132029308;
            if (zA1X) {
                i = 2132029307;
            }
        }
        return C18N.A17(string, C18N.A0t(context, i));
    }
}
