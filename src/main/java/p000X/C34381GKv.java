package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.GKv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34381GKv {
    public final int A00;
    public final ImmutableList A01;
    public final CharSequence A02;
    public final Integer A03;

    public C34381GKv(ImmutableList immutableList, CharSequence charSequence, Integer num) {
        this.A03 = num;
        this.A02 = charSequence;
        this.A01 = immutableList;
        int size = 0;
        if (immutableList != null) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                size += ((C32657FTw) it.next()).A00.size();
            }
        }
        this.A00 = size;
    }

    public static C34381GKv A00(ImmutableList immutableList, CharSequence charSequence) {
        Preconditions.checkNotNull(immutableList);
        C32657FTw c32657FTw = new C32657FTw();
        c32657FTw.A00 = immutableList;
        c32657FTw.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C34381GKv(ImmutableList.m411of((Object) c32657FTw), charSequence, C0RG.A00);
    }

    public ImmutableList A01() {
        ImmutableList immutableList = this.A01;
        if (immutableList == null || immutableList.isEmpty()) {
            return ImmutableList.m410of();
        }
        if (immutableList.size() == 1) {
            return ((C32657FTw) C18N.A0p(immutableList)).A00;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            builder.addAll(((C32657FTw) it.next()).A00);
        }
        return builder.build();
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("State: ");
        switch (this.A03.intValue()) {
            case 0:
                str = "OK";
                break;
            case 1:
                str = "EMPTY_CONSTRAINT";
                break;
            default:
                str = "EXCEPTION";
                break;
        }
        sbA0k.append(str);
        sbA0k.append(", ");
        sbA0k.append("Constraints: ");
        sbA0k.append(this.A02);
        ImmutableList immutableList = this.A01;
        if (immutableList != null) {
            sbA0k.append(", ");
            sbA0k.append("Count: ");
            sbA0k.append(immutableList.size());
        }
        return sbA0k.toString();
    }
}
