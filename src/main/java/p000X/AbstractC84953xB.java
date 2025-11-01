package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;

/* renamed from: X.3xB */
/* loaded from: classes3.dex */
public abstract class AbstractC84953xB {
    /* JADX WARN: Removed duplicated region for block: B:38:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ArrayList A00() {
        EnumC84963xC enumC84963xC;
        C0M4 c0m4;
        ArrayList arrayList = new ArrayList();
        if (!AbstractC84943xA.A00() || !C18N.A1X((C4A5) C273418w.A0D(AbstractC84943xA.A00), 72343183593449129L)) {
            if (AbstractC84943xA.A00() && C18N.A1X((C4A5) C273418w.A0D(AbstractC84943xA.A00), 72343183593514666L)) {
                enumC84963xC = EnumC84963xC.A0s;
            }
            c0m4 = AbstractC84943xA.A00.A00;
            if (((MobileConfigUnsafeContext) ((C4A5) c0m4.get())).Ac4(72343913737758977L)) {
                String strBGD = ((MobileConfigUnsafeContext) ((C4A5) c0m4.get())).BGD(72906863691235921L);
                C24750yX.A0C(strBGD);
                if ("44_12".equals(strBGD)) {
                    arrayList.add(EnumC84963xC.A0E);
                }
                if ("48_12".equals(strBGD)) {
                    arrayList.add(EnumC84963xC.A0F);
                }
            }
            if (((MobileConfigUnsafeContext) ((C4A5) c0m4.get())).Ac4(72343879378020596L)) {
                arrayList.add(EnumC84963xC.A0o);
            }
            if (((MobileConfigUnsafeContext) ((C4A5) c0m4.get())).Ac4(72343939507562767L)) {
                arrayList.add(EnumC84963xC.A0J);
            }
            return arrayList;
        }
        enumC84963xC = EnumC84963xC.A0r;
        arrayList.add(enumC84963xC);
        c0m4 = AbstractC84943xA.A00.A00;
        if (((MobileConfigUnsafeContext) ((C4A5) c0m4.get())).Ac4(72343913737758977L)) {
        }
        if (((MobileConfigUnsafeContext) ((C4A5) c0m4.get())).Ac4(72343879378020596L)) {
        }
        if (((MobileConfigUnsafeContext) ((C4A5) c0m4.get())).Ac4(72343939507562767L)) {
        }
        return arrayList;
    }
}
