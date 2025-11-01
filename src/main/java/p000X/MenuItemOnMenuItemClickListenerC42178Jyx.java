package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.model.groupedmessages.GroupedMessageForwardMetadata;

/* renamed from: X.Jyx */
/* loaded from: classes8.dex */
public final class MenuItemOnMenuItemClickListenerC42178Jyx implements MenuItem.OnMenuItemClickListener {

    /* renamed from: $t */
    public final int f2305$t;
    public final Object A00;
    public final Object A01;

    public MenuItemOnMenuItemClickListenerC42178Jyx(Object obj, Object obj2, int i) {
        this.f2305$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:163:? A[RETURN, SYNTHETIC] */
    @Override // android.view.MenuItem.OnMenuItemClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onMenuItemClick(MenuItem menuItem) {
        String string;
        EnumC39804IvB enumC39804IvB;
        DialogC37892Hzi dialogC37892Hzi;
        switch (this.f2305$t) {
            case 0:
                InterfaceC44543KyP interfaceC44543KyPA0B = ((HTZ) this.A00).A0B();
                if (interfaceC44543KyPA0B == null) {
                    throw AnonymousClass001.A0O();
                }
                AbstractC36680HbT.A00((C36624HaZ) this.A01, C44871L9k.A01, interfaceC44543KyPA0B);
                return true;
            case 1:
                ((ViewOnClickListenerC42210JzT) this.A00).onClick((View) this.A01);
                return true;
            case 2:
                ((J7j) this.A00).A00();
                return true;
            case 3:
                J7j j7j = (J7j) this.A00;
                InterfaceC164647mX interfaceC164647mX = j7j.A08;
                GroupedMessageForwardMetadata groupedMessageForwardMetadata = (GroupedMessageForwardMetadata) interfaceC164647mX.B09(C130796Dj.A00);
                if (groupedMessageForwardMetadata == null || groupedMessageForwardMetadata.A01 == null) {
                    j7j.A07.BPf(j7j.A05, new KI0(j7j), interfaceC164647mX);
                } else {
                    j7j.A07.BPe(j7j.A05, new C42705KHz(), interfaceC164647mX);
                }
                return true;
            case 4:
                C24750yX.A0G(menuItem, 0);
                K06 k06 = (K06) this.A01;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                CharSequence title = menuItem.getTitle();
                JXN jxn = k06.A04;
                if (title == null || (string = title.toString()) == null) {
                    string = "";
                }
                Resources resources = jxn.A00;
                if (C24750yX.areEqual(resources.getString(2132035223), string)) {
                    enumC39804IvB = EnumC39804IvB.A02;
                } else if (C24750yX.areEqual(resources.getString(2132035232), string)) {
                    enumC39804IvB = EnumC39804IvB.A03;
                } else {
                    if (!C24750yX.areEqual(resources.getString(2132035234), string)) {
                        if (C24750yX.areEqual(resources.getString(2132035230), string)) {
                            enumC39804IvB = EnumC39804IvB.A05;
                        }
                        jxn.A01(fbUserSession, string);
                        dialogC37892Hzi = k06.A01;
                        if (dialogC37892Hzi.isShowing()) {
                            return true;
                        }
                        AbstractMenuC37525HsK abstractMenuC37525HsK = dialogC37892Hzi.A01;
                        if (abstractMenuC37525HsK == null) {
                            C24750yX.A0O("bottomSheetMenu");
                            throw C0RU.createAndThrow();
                        }
                        int size = abstractMenuC37525HsK.size();
                        for (int i = 0; i < size; i++) {
                            MenuItem item = abstractMenuC37525HsK.getItem(i);
                            if (item == null) {
                                return true;
                            }
                            item.setChecked(false).setIcon((Drawable) null);
                        }
                        menuItem.setChecked(true).setIcon(k06.A00);
                        return true;
                    }
                    enumC39804IvB = EnumC39804IvB.A04;
                }
                string = enumC39804IvB.toString();
                jxn.A01(fbUserSession, string);
                dialogC37892Hzi = k06.A01;
                if (dialogC37892Hzi.isShowing()) {
                }
                break;
            default:
                ((C42019Jtv) this.A01).A07();
                return true;
        }
    }
}
