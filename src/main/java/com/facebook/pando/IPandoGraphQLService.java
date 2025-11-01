package com.facebook.pando;

import java.util.concurrent.Executor;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.InterfaceC44248KtU;
import p000X.InterfaceC50510OWb;

/* loaded from: classes9.dex */
public interface IPandoGraphQLService {

    /* loaded from: classes3.dex */
    public final class Result {
        public final Token cancelToken;
        public final Object tree;

        public Result(Object obj, Token token) {
            C24750yX.A0G(token, 2);
            this.tree = obj;
            this.cancelToken = token;
        }

        public static /* synthetic */ Result copy$default(Result result, Object obj, Token token, int i, Object obj2) {
            if ((i & 1) != 0) {
                obj = result.tree;
            }
            if ((i & 2) != 0) {
                token = result.cancelToken;
            }
            C24750yX.A0G(token, 1);
            return new Result(obj, token);
        }

        public final Object component1() {
            return this.tree;
        }

        public final Token component2() {
            return this.cancelToken;
        }

        public final Result copy(Object obj, Token token) {
            C24750yX.A0G(token, 1);
            return new Result(obj, token);
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj instanceof Result) {
                    Result result = (Result) obj;
                    if (!C24750yX.areEqual(this.tree, result.tree) || !C24750yX.areEqual(this.cancelToken, result.cancelToken)) {
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (AnonymousClass001.A00(this.tree) * 31) + this.cancelToken.hashCode();
        }

        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Result(tree=");
            sbA0k.append(this.tree);
            sbA0k.append(", cancelToken=");
            return AnonymousClass001.A0a(this.cancelToken, sbA0k);
        }
    }

    /* loaded from: classes3.dex */
    public interface Token extends InterfaceC44248KtU {
    }

    PandoGraphQLConsistencyJNI graphQLConsistency();

    Result initiate(String str, PandoGraphQLRequest pandoGraphQLRequest, InterfaceC50510OWb interfaceC50510OWb, Executor executor);
}
