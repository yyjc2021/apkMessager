package p000X;

import java.util.Iterator;

/* loaded from: classes8.dex */
public abstract class JH8 {
    public static final EnumC39904Iwn A00(String str) {
        Object next;
        Iterator<E> it = EnumC39904Iwn.A00.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (AbstractC18140lj.A0c(((EnumC39904Iwn) next).serverName, str, true)) {
                break;
            }
        }
        EnumC39904Iwn enumC39904Iwn = (EnumC39904Iwn) next;
        return enumC39904Iwn == null ? EnumC39904Iwn.A09 : enumC39904Iwn;
    }
}
