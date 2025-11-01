package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fury.context.ReqContext;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.composer.platformmenu.row.PlatformMenuOptionsRow;
import com.facebook.messaging.composer.platformmenu.row.PlatformMenuRow;
import com.facebook.messaging.composer.platformmenu.row.PlatformMenuSendMessageRow;
import com.facebook.messaging.composer.platformmenu.view.PlatformMenuView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Stack;

/* renamed from: X.6bJ */
/* loaded from: classes4.dex */
public final class C136916bJ {
    public Context A00;
    public C0X0 A01;
    public C4EB A02;
    public InterfaceC76673fl A03;
    public EnumC77883jb A04;
    public C152547Bn A05;
    public PlatformMenuView A06;
    public ThreadKey A07;
    public MigColorScheme A08;
    public Integer A09;
    public Stack A0A;
    public boolean A0B;
    public final C49Y A0C;
    public final C0M4 A0D = new C271918d((InterfaceC76673fl) null, 101203);
    public final C0M4 A0E = new C271818c(65727);
    public final C0M4 A0F;
    public final C0M4 A0G;
    public final C136926bK A0H;
    public final C0M4 A0I;
    public final C0M4 A0J;

    public C136916bJ(C45U c45u) {
        new C271918d((InterfaceC76673fl) null, 147728);
        this.A0F = new C271918d((InterfaceC76673fl) null, 82515);
        this.A0G = new C271818c(67301);
        this.A0J = new C271818c(16494);
        this.A0I = new C271918d((InterfaceC76673fl) null, 66577);
        Context context = (Context) AbstractC272018e.A09(null, 66026);
        this.A00 = context;
        this.A0C = (C49Y) C28231Dh.A01(context, 65619);
        this.A0A = new Stack();
        this.A0B = false;
        this.A0H = new C136926bK(this);
        this.A03 = c45u.BBz();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A00(FbUserSession fbUserSession) {
        EnumC77883jb enumC77883jb;
        if (this.A06 == null || this.A07 == null) {
            return;
        }
        ImmutableList immutableListA01 = ((C51482Pr) C1C7.A03(this.A03, fbUserSession, 16788)).A01(this.A07);
        if (immutableListA01.size() == 1) {
            enumC77883jb = EnumC77883jb.A02;
            if (!enumC77883jb.equals(((CallToAction) immutableListA01.get(0)).A06)) {
                enumC77883jb = EnumC77883jb.A03;
            }
        }
        this.A04 = enumC77883jb;
    }

    public static void A01(FbUserSession fbUserSession, C136916bJ c136916bJ, ImmutableList immutableList, int i) {
        String string;
        if (c136916bJ.A06 == null || c136916bJ.A04 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            PlatformMenuRow platformMenuRow = (PlatformMenuRow) it.next();
            if (platformMenuRow instanceof PlatformMenuOptionsRow) {
                arrayList.add(((PlatformMenuOptionsRow) platformMenuRow).A00.A0E);
            }
        }
        c136916bJ.A08 = (MigColorScheme) AbstractC272018e.A09(c136916bJ.A03, 66203);
        c136916bJ.A0F.get();
        ThreadKey threadKey = c136916bJ.A07;
        C24750yX.A0G(fbUserSession, 0);
        C56332fO c56332fO = new C56332fO(C1NF.A00((C1NF) AbstractC93754aD.A0K(), C1OD.A02, "ls_persistent_menu_impression"), 83);
        if (c56332fO.A00.isSampled()) {
            C7D2 c7d2 = new C7D2();
            if (threadKey == null || (string = Long.valueOf(threadKey.A02).toString()) == null) {
                string = "";
            }
            c7d2.A07("id", string);
            c56332fO.A09(c7d2, "page");
            C7D1 c7d1 = new C7D1();
            c7d1.A05(Property.SYMBOL_Z_ORDER_SOURCE, Integer.valueOf(i));
            c7d1.A08(AbstractC165597oP.A00(98), arrayList);
            c7d1.A05("type", 55);
            c56332fO.A09(c7d1, "menu");
            c56332fO.Beo();
        }
        c136916bJ.A0A.push(immutableList);
        c136916bJ.A06.A0F(fbUserSession, (C113595Um) c136916bJ.A0G.get(), c136916bJ.A04, c136916bJ.A0H, c136916bJ.A08, immutableList);
    }

    public static void A02(C136916bJ c136916bJ, Integer num) {
        int i;
        String strA0T;
        int iA00;
        PlatformMenuView platformMenuView = c136916bJ.A06;
        if (platformMenuView != null) {
            Integer num2 = C0RG.A00;
            boolean zEquals = num2.equals(num);
            if (platformMenuView.A04) {
                if (zEquals) {
                    platformMenuView.A08.A05(0, true);
                    iA00 = PlatformMenuView.A01(platformMenuView);
                } else {
                    iA00 = PlatformMenuView.A00(platformMenuView);
                }
                PlatformMenuView.A03(platformMenuView, iA00);
            }
            if (C0RG.A01.equals(num)) {
                c136916bJ.A09 = num;
            } else {
                c136916bJ.A09 = num2;
            }
            C95M c95m = (C95M) c136916bJ.A0I.get();
            Integer num3 = c136916bJ.A09;
            ThreadKey threadKey = c136916bJ.A07;
            if (num3 == null || threadKey == null) {
                return;
            }
            C0M4 c0m4 = c95m.A02;
            FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
            C28051Cd c28051Cd = C95M.A04;
            String strBGI = fbSharedPreferences.BGI(c28051Cd, null);
            HashMap mapA00 = strBGI != null ? C95M.A00(c95m, strBGI) : AnonymousClass001.A0w();
            c95m.A00 = mapA00;
            if (mapA00 == null) {
                mapA00 = AnonymousClass001.A0w();
                c95m.A00 = mapA00;
            }
            if (mapA00.size() > 30) {
                mapA00.clear();
            }
            HashMap map = c95m.A00;
            String string = threadKey.toString();
            switch (num3.intValue()) {
                case 1:
                    i = 1;
                    break;
                case 2:
                    i = 2;
                    break;
                default:
                    i = 0;
                    break;
            }
            map.put(string, Integer.valueOf(i));
            C48c c48cEdit = ((FbSharedPreferences) c0m4.get()).edit();
            try {
                strA0T = c95m.A03.A0T(c95m.A00);
            } catch (AbstractC79203mA e) {
                C18N.A0I(c95m.A01).softReport("Invalid ThreadKey MenuState Map", "", e);
                strA0T = null;
            }
            c48cEdit.CkF(c28051Cd, strA0T);
            c48cEdit.commit();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0148 A[Catch: all -> 0x015c, TryCatch #1 {all -> 0x015c, blocks: (B:96:0x0015, B:98:0x001a, B:100:0x0020, B:102:0x0028, B:105:0x002e, B:107:0x003a, B:108:0x003e, B:110:0x0044, B:112:0x004e, B:113:0x0051, B:114:0x0055, B:115:0x0069, B:117:0x007d, B:118:0x0083, B:120:0x0089, B:123:0x008f, B:128:0x0098, B:130:0x009d, B:131:0x00a6, B:133:0x00aa, B:136:0x00b1, B:138:0x00b8, B:139:0x00c0, B:140:0x00c7, B:142:0x00cd, B:143:0x00df, B:145:0x00f6, B:147:0x0107, B:149:0x010f, B:151:0x0119, B:154:0x0135, B:155:0x013b, B:152:0x0131, B:163:0x014a, B:162:0x0148), top: B:176:0x0015 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(FbUserSession fbUserSession, ThreadKey threadKey, int i, boolean z) {
        Integer num;
        String strBGI;
        int i2;
        C0M4 c0m4 = this.A0J;
        ((QuickPerformanceLogger) c0m4.get()).markerStart(508629031);
        int i3 = 0;
        ReqContext reqContextA04 = C03H.A04("ComponentPlatformMenuController", 0);
        try {
            ThreadKey threadKey2 = this.A07;
            if (threadKey2 == null || !threadKey2.equals(threadKey) || this.A0A.empty() || this.A09 == null || z) {
                this.A07 = threadKey;
                C51482Pr c51482Pr = (C51482Pr) C1C7.A03(this.A03, fbUserSession, 16788);
                ImmutableList immutableListA01 = c51482Pr.A01(threadKey);
                PlatformMenuView platformMenuView = this.A06;
                if (platformMenuView != null) {
                    platformMenuView.A01 = immutableListA01.size();
                }
                if (immutableListA01.isEmpty()) {
                    boolean z2 = this.A0B;
                    PlatformMenuView platformMenuView2 = this.A06;
                    if (platformMenuView2 != null) {
                        platformMenuView2.setVisibility(z2 ? 0 : 8);
                    }
                    if (z2) {
                        if (!this.A0B && c51482Pr.A03(threadKey)) {
                            i3 = 1;
                        }
                        ImmutableList.Builder builder = new ImmutableList.Builder();
                        if (i3 != 0) {
                            builder.add((Object) new PlatformMenuSendMessageRow());
                        }
                        C4GG it = immutableListA01.iterator();
                        C24750yX.A0C(it);
                        while (it.hasNext()) {
                            CallToAction callToAction = (CallToAction) it.next();
                            C24750yX.A0F(callToAction);
                            builder.add((Object) new PlatformMenuOptionsRow(callToAction));
                        }
                        ImmutableList immutableListBuild = builder.build();
                        C24750yX.A0C(immutableListBuild);
                        A00(fbUserSession);
                        A01(fbUserSession, this, immutableListBuild, i);
                        C95M c95m = (C95M) this.A0I.get();
                        if (threadKey == null || (strBGI = ((FbSharedPreferences) c95m.A02.get()).BGI(C95M.A04, null)) == null) {
                            num = C0RG.A01;
                            A02(this, num);
                            ((QuickPerformanceLogger) c0m4.get()).markerEnd(508629031, (short) 2);
                        } else {
                            HashMap mapA00 = C95M.A00(c95m, strBGI);
                            c95m.A00 = mapA00;
                            if (mapA00 != null && mapA00.containsKey(threadKey.toString())) {
                                int iIntValue = ((Integer) c95m.A00.get(threadKey.toString())).intValue();
                                Integer[] numArrA00 = C0RG.A00(3);
                                int length = numArrA00.length;
                                int i4 = 0;
                                while (true) {
                                    if (i4 < length) {
                                        num = numArrA00[i4];
                                        switch (num.intValue()) {
                                            case 1:
                                                i2 = 1;
                                                break;
                                            case 2:
                                                i2 = 2;
                                                break;
                                            default:
                                                i2 = 0;
                                                break;
                                        }
                                        if (i2 != iIntValue) {
                                            i4++;
                                        }
                                    } else {
                                        num = null;
                                    }
                                }
                            }
                            A02(this, num);
                            ((QuickPerformanceLogger) c0m4.get()).markerEnd(508629031, (short) 2);
                        }
                    } else {
                        C18N.A0V(c0m4).markerEnd(508629031, (short) 2);
                    }
                }
            } else {
                ImmutableList immutableList = (ImmutableList) this.A0A.pop();
                if (this.A06 != null) {
                    C4GG it2 = immutableList.iterator();
                    while (it2.hasNext()) {
                        if (!(((PlatformMenuRow) it2.next()) instanceof PlatformMenuSendMessageRow)) {
                            i3++;
                        }
                    }
                    this.A06.A01 = i3;
                }
                A00(fbUserSession);
                A01(fbUserSession, this, immutableList, i);
                A02(this, this.A09);
                C18N.A0V(c0m4).markerEnd(508629031, (short) 2);
            }
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
        } catch (Throwable th) {
            if (reqContextA04 != null) {
                try {
                    reqContextA04.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    public boolean A04(FbUserSession fbUserSession, ThreadKey threadKey) {
        C51482Pr c51482Pr = (C51482Pr) C1C7.A03(this.A03, fbUserSession, 16788);
        if (threadKey == null) {
            return false;
        }
        c51482Pr.A02();
        return (c51482Pr.A01(threadKey).isEmpty() && c51482Pr.A03(threadKey) && !this.A0B) ? false : true;
    }

    public boolean A05(FbUserSession fbUserSession, ThreadKey threadKey) {
        if (threadKey == null) {
            return false;
        }
        C51482Pr c51482Pr = (C51482Pr) C1C7.A03(this.A03, fbUserSession, 16788);
        c51482Pr.A02();
        return (c51482Pr.A01(threadKey).isEmpty() && c51482Pr.A03(threadKey) && !this.A0B) ? false : true;
    }
}
