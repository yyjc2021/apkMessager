package p000X;

import com.google.common.collect.BoundType;
import com.google.common.collect.SortedMultisetBridge;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.Set;

/* renamed from: X.Rxn, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC56189Rxn<E> extends SortedMultisetBridge<E>, InterfaceC165577oE<E> {
    InterfaceC56189Rxn ANr();

    NavigableSet AQH();

    QRh AUr();

    InterfaceC56189Rxn BS7(BoundType upperBound, Object boundType);

    QRh Bd2();

    QRh Chb();

    QRh Chc();

    InterfaceC56189Rxn DDi(BoundType lowerBound, BoundType lowerBoundType, Object upperBound, Object upperBoundType);

    InterfaceC56189Rxn DEZ(BoundType lowerBound, Object boundType);

    Comparator comparator();

    Set entrySet();
}
