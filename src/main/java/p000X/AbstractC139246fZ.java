package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.model.MontageCard;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.6fZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC139246fZ {
    public static final int A00(List list) {
        C24750yX.A0G(list, 0);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((MontageCard) list.get(i)).A0R) {
                return i;
            }
        }
        return -1;
    }

    public static final ImmutableList A01(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        ArrayList arrayList = new ArrayList(immutableList.size());
        arrayList.addAll(immutableList);
        C0VB.A02(arrayList, new C187428rm((Function2) C7BX.A00, 6));
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList);
        C24750yX.A0C(immutableListCopyOf);
        return immutableListCopyOf;
    }

    public static final boolean A02(Message message) {
        return message.A1k != null && C0RG.A00 == message.A1M;
    }
}
